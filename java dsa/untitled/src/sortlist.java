import java.util.Scanner;
class de {
    int data;
    de next;
    de(int data) {
        this.data = data;
        this.next = null;
    }
}
public class sortlist {
    static de head = null;
    static de tail = null;

    // Create linked list
    static void create(int data) {
        de newNode = new de(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    // Print linked list
    static void print() {
        de temp = head;
        while (temp != null) {
            System.out.print(temp.data + " → ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Sort linked list using Bubble Sort
    static void sort() {
        de temp = head;
        if (head == null) return;
        while (temp != null) {
            de min = temp;
            de ind = temp.next;
            while (ind != null) {
                if (ind.data < min.data)
                    min = ind;
                ind = ind.next;
            }
            int c = temp.data;
            temp.data = min.data;
            min.data = c;
            temp = temp.next;
        }
    }
    // Main method
    public static void main(String[]args) {
        Scanner s = new Scanner(System.in);
        while (true) {
            int val = s.nextInt();
            if (val == -1) break;
            create(val);
        }
        System.out.println("\nOriginal List:");
        print();
        sort();
        System.out.println("\nSorted List:");
        print();
    }
}
