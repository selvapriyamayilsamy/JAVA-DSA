import java.util.Scanner;
class nd {
    int data;
    nd next;

    nd(int data) {
        this.data = data;
        this.next = null;
    }
}
public class append {
    static nd head = null;
    static nd tail = null;

    static void create(int data) {
        nd newnode = new nd(data);
        if (head == null) {
            head = newnode;
            tail = newnode;
        } else {
            tail.next = newnode;
            tail = newnode;
        }
    }
    static void print() {
        nd temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    static void removeDuplicates() {
        nd current = head;
        while (current != null && current.next != null) {
            if (current.data == current.next.data) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        while (true) {
            int v = s.nextInt();
            if (v != -1)
                create(v);
            else
                break;
        }
        removeDuplicates();  // Call to remove duplicates
        print();
    }

}
