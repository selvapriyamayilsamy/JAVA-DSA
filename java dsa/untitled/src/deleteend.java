import java.util.Scanner;
class nodee1{
    int data;
    nodee1 next;
    nodee1(int data){
        this.data=data;
        this.next=null;
    }
}

    public class deleteend {

        static nodee1 head = null;
        static nodee1 tail = null;
        static void create(int data) {
            nodee1 newnode = new nodee1(data);
            if (head == null) {
                head = newnode;
                tail = newnode;
            } else {
                tail.next = newnode;
                tail = newnode;
            }
        }

        static void print() {
            nodee1 temp = head;
            while (temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }
        static void deleteAtEnd() {
            if (head.next == null) {
                head = null;
                tail = null;
                return;
            }
            nodee1 temp = head;
            while (temp.next.next != null)
                temp = temp.next;

            temp.next = null;
            tail = temp;
        }

        public static void main(String[] args) {
            Scanner s = new Scanner(System.in);
            int n = s.nextInt();
            for (int i = 0; i < n; i++) {
                int data = s.nextInt();
                create(data);
            }
            //     int v=s.nextInt();

            deleteAtEnd();
            print();
        }
    }
