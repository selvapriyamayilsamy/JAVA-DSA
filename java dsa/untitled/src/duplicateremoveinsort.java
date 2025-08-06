import java.util.Scanner;
class nd1 {
    int data;
    nd1 next;
    nd1(int data) {
        this.data = data;
        this.next = null;
    }
}
public class duplicateremoveinsort {
    static nd1 head = null;
    static nd1 tail = null;

    static void create(int data) {
        nd1 newnode = new nd1(data);
        if (head == null) {
            head = newnode;
            tail = newnode;
        } else {
            tail.next = newnode;
            tail = newnode;
        }
    }
    static void print() {
        nd1 temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    static void removeDuplicates() {
        nd1 temp = head;
        while (temp != null && temp.next != null) {
            if (temp.data == temp.next.data) {
                temp.next = temp.next.next;
            } else {
                temp = temp.next;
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
        removeDuplicates();
        print();
    }
}
