import java.util.*;
class nods{
    int data;
    nods next;
    nods(int data){
        this.data=data;
        this.next=null;
    }
}

public class homework {

    static nods head = null;
    static nods tail = null;

    static void create(int data) {
        nods newnode = new nods(data);
        if (head == null) {
            head = newnode;
            tail = newnode;
        } else {
            tail.next = newnode;
            tail = newnode;
        }

    }
    static void insertb(int data){
        nods newnode=new nods(data);
        newnode.next=head;
        head=newnode;
        if(tail==null)
            tail=newnode;
    }
    static void inserte(int data){
        nods newnode= new nods(data);
        if(head==null){
            head=null;
            tail=null;
        }
        else{
            tail.next=newnode;
            tail=newnode;
        }

    }
    static void pinsert(int pos,int data){
        nods temp=head;
        nods newnode=new nods(data);
        for(int i=1;i<pos-1;i++) {
            temp = temp.next;
        }
            newnode.next=temp.next;
            temp.next=newnode;
        }


    static void print(){
        nods temp= head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    static void deleteb(){
        nods tem=head;
        head=head.next;
        tem.next=null;
        //while(tem!=null)
         //   tem=tem.next;
    }
    static void deletee(){
        nods tem=head;
        while(tem.next.next!=null)
            tem=tem.next;
        tem.next=null;
    }
    static void deletep(int pos){
        nods tem=head;
        for(int i=1;i<pos-1;i++){
            tem=tem.next;

        }

    }
    public static void main(String[]args){
        Scanner s =new Scanner(System.in);
        //int n=s.nextInt();
        while(true){
            int v=s.nextInt();
            if(v!=-1)
            create(v);
            else
                break;
        }
        int pos=s.nextInt();
        int e=s.nextInt();
        System.out.println("Insert At begin");
        insertb(e);
        print();
        System.out.println("Insert At end");
        inserte(e);
        print();
        System.out.println("insert At pos");
       pinsert(pos,e);
      print();
        System.out.print("delete at begin");
        deleteb();
        print();
        System.out.print("delete end");
        deletee();
        print();
        System.out.print("delte at pos");
        deletep(pos);
        print();
    }
}


