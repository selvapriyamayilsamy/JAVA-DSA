import java.util.*;
    class ndd1 {
        int data;
        ndd1 next;
        ndd1 prev;
        ndd1(int data)
        {
            this.data = data;
            this.next = null;
            this.prev=null;
        }
    }
public class doublell
{
        static ndd1 head = null;
        static ndd1 tail = null;

        static void create(int data)
        {
            ndd1 newnode = new ndd1(data);
            if (head == null)
            {
                head = newnode;
                tail = newnode;
            }
            else
            {
                newnode.prev=tail;
                tail.next = newnode;
                tail = newnode;
            }
        }
        static void print()//forward print or access
        {
            ndd1 temp = head;
            while (temp != null)
            {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }
        static void revprint(){
            ndd1 temp=tail;
            while(temp!=null){
                System.out.println(temp.data);
                temp=temp.prev;
            }
        }
        static void insertdl(int pos,int data){
            ndd1 newnode= new ndd1(data);
            ndd1 temp=head;
            for(int i=1;i<pos-1;i++){
                temp=temp.next;
            }
            if(temp==null){
                System.out.println("invalid");
                return;
            }
            newnode.next=temp.next;
            newnode.prev=temp;
            temp.next.prev=newnode;
            temp.next=newnode;
        }
        static void insertb(int data){
            ndd1 newnode=new ndd1(data);

            newnode.next=head;
            head.prev=newnode;
            head=newnode;

        }
        static void inserte(int pos, int data){
            ndd1 newnode= new ndd1(data);
            ndd1 temp=tail;
            newnode.prev=tail;
            tail.next=newnode;
            tail=newnode;
        }
        static void deletep(int pos){
            ndd1 newnode=new ndd1(pos);
            ndd1 temp=head;
            if(head==null)
                return;

            for(int i=1;i<pos-1&&temp.next.next!=null;i++){
                temp=temp.next;
            }
          //  if(temp.next.next!=null){
            temp.next=temp.next.next;
            temp.next.prev=temp;
            //}

        }
        static void rotate(int k){
            ndd1 newnode= new ndd1(k);
            int count=0;
            ndd1 temp= head;
            while(temp!=null){
                temp=temp.next;
                count++;
            }
            temp.next=head;
            k=k%count;
            for(int i=1;i<count-k;i++){
                temp=temp.next;
            }
            temp.next=head;
            temp.next=null;
            temp=tail;

        }
        public static void main(String[]args){
            Scanner s= new Scanner(System.in);
            while(true){
                int v=s.nextInt();
                if(v!=-1)
                    create(v);
                else
                    break;
            }
           int pos=s.nextInt();
           // int e=s.nextInt();
          //  inserte(pos,e);
            deletep(pos);
            print();
            revprint();

        }

}


