import java.util.Scanner;
class ne {
    int data;
    ne next;
    ne(int data) {
        this.data = data;
        this.next = null;
    }
}
public class serachlist {
    static ne head = null;
    static ne tail = null;

    // Create the linked list
    static void create(int data) {
        ne newNode = new ne(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    // Search for a value in the list
    static boolean search(int key) {
        ne temp = head;
        while (temp != null) {
            if (temp.data == key)
                return true;
            temp = temp.next;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter elements of the list (-1 to stop):");
        while (true) {
            int val = s.nextInt();
            if (val == -1) break;
            create(val);
        }

        System.out.print("Enter value to search: ");
        int key = s.nextInt();

        if (search(key))
            System.out.println("Value found in the list.");
        else
            System.out.println("Value not found.");
    }
}
