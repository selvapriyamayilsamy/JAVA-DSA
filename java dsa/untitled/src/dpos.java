import java.util.Scanner;
class node1{
    int data;
    node1 next;
    node1(int data){
        this.data=data;
        this.next=null;
    }
}

public class dpos {

        static node1 head = null;
        static node1 tail = null;
        static void create(int data) {
            node1 newnode = new node1(data);
            if (head == null) {
                head = newnode;
                tail = newnode;
            } else {
                tail.next = newnode;
                tail = newnode;
            }
        }

        static void print() {
            node1 temp = head;
            while (temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }
       static void delpos(int pos) {
           if (head == null)
               return;

           if (pos == 1) {
               head = head.next;
               return;
           }
           node1 temp = head;
           for (int i = 1; i < pos - 1; i++) {
               if (temp == null || temp.next == null)
                   return;
               temp = temp.next;
           }
           if(temp.next==null)
               return ;
           temp.next=temp.next.next;
       }
       static void delval(int val){//delete only 1st occurance of the value but no all
            if(head==null)
                return ;
            if(head.data==val){
                head=head.next;
                return;}
            node1 temp=head;
            while(temp.next!=null&& temp.next.data!=val)// inga nama val vara vara move agum once val vanthuchu na val move agathu stop agirum
                temp=temp.next;
            temp.next=temp.next.next;// above stop agirukum so temp.next = val to be deleted so we can give next next

       }
       static void delvalall(int val){
           while (head != null && head.data == val) {
               head = head.next;
           }
           if (head == null) return;
           node1 temp = head;

           while (temp.next != null) {
               if (temp.next.data == val) {
                   temp.next = temp.next.next;
               } else {
                   temp = temp.next;
               }
           }
       }

        public static void main(String[] args) {
            Scanner s = new Scanner(System.in);
            int n = s.nextInt();
            for (int i = 0; i < n; i++) {
                int data = s.nextInt();
                create(data);
            }
            //     int v=s.nextInt();
//int pos=s.nextInt();
           // delpos(pos);
            int val=s.nextInt();
           // delval(val);
            delvalall(val);
            print();
        }
    }


