import java.util.*;
class no{
    int data;
    no next;
    no(int data){
        this.data=data;
        this.next=null;
    }
}
public class einsert {
    static no head = null;
    static no tail = null;

    static void create(int data) {
        no newnode = new no(data);
        if (head == null) {
            head = newnode;
            tail = newnode;
        } else {
            tail.next = newnode;
            tail = newnode;
        }

    }
//If yes, it sets both head and tail to the new node.
//If not, it adds the new node after the current tail and moves the tail pointer to the new node.
    static void insert(int data) {
        no newnode = new no(data);
        if (head == null) {
            head = newnode;
            tail = newnode;
        } else {
            tail.next = newnode;
            tail = newnode;
        }
    }

    static void print() {
        no temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        for (int i = 0; i < n; i++) {
            int data = s.nextInt();
            create(data);
        }
        int ele = s.nextInt();
        insert(ele);
        print();
    }
}