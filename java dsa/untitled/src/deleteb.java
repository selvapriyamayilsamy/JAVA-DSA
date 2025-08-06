import java.util.Scanner;
class nodee{
    int data;
    nodee next;
    nodee(int data){
        this.data=data;
        this.next=null;
    }
}
public class deleteb {

        static nodee head = null;
        static nodee tail = null;
        static void create(int data) {
            nodee newnode = new nodee(data);
            if (head == null) {
                head = newnode;
                tail = newnode;
            } else {
                tail.next = newnode;
                tail = newnode;
            }

        }

        static void print() {
            nodee temp = head;
            while (temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }
static void bdel(){
            if(head==null){
                System.out.println("empty list");
            }
            else head=head.next;

            //here we head to next value so the starting elemtn is getiing  removed
}
        public static void main(String[] args) {
            Scanner s = new Scanner(System.in);
            int n = s.nextInt();
            for (int i = 0; i < n; i++) {
                int data = s.nextInt();
                create(data);
            }
       //     int v=s.nextInt();
bdel();
            print();
        }
    }

