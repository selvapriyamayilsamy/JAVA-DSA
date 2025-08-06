// linked list hvae 1 2 3
//temp is [1]
//next = temp.next;
//→ next = [2] (save the link to the next node)


//temp.next = prev;
//→ temp.next = null (make [1] point backward to null, since prev is null)

//prev = temp;
//→ prev = [1] → null
//temp = next;
//→ temp = [2] → [3] → null (move forward)
//        ✅ Now list looks like this:


//[1] → null     [2] → [3] → null
//        ↑
//      prev
//🔁 Iteration 2
//        👀 temp is [2]
//next = temp.next;
//→ next = [3]

//temp.next = prev;
//→ temp.next = [1] (reverse link)
//prev = temp;
//→ prev = [2] → [1] → null
//
//temp = next;
//→ temp = [3] → null

//[2] → [1] → null     [3] → null
//        ↑
//prev
//🔁 Iteration 3
//        👀 temp is [3]
//next = temp.next;
//→ next = null
//
//temp.next = prev;
//→ temp.next = [2]
//
//prev = temp;
//→ prev = [3] → [2] → [1] → null
//
//temp = next;
//→ temp = null (loop ends)
//
//        ✅ Final reversed list:
//
//plaintext
//        Copy
//Edit
//[3] → [2] → [1] → null
//        ↑
//head
//🔚 Final Return
//Return prev → now prev is the head of the reversed list

import java.util.Scanner;

class Noe {
    int data;
    Noe next;

    Noe(int data) {
        this.data = data;
        this.next = null;
    }
}

public class reverse {

    static Noe head = null;
    static Noe tail = null;

    // Create the linked list
    static void create(int data) {
        Noe newnode = new Noe(data);
        if (head == null) {
            head = newnode;
            tail = newnode;
        } else {
            tail.next = newnode;
            tail = newnode;
        }
    }

    // Print the linked list
    static void print(Noe node) {
        Noe temp = node;
        while (temp != null) {
            System.out.print(temp.data );
            temp = temp.next;
        }
        //System.out.println("null");
    }

    // Reverse the linked list
    static Noe rev(Noe head) {
        Noe prev = null;// it store the perv add
        Noe temp = head;
        Noe next = null;

        while (temp != null) {
            next = temp.next;
            temp.next = prev;
            prev = temp;
            temp = next;
        }
        return prev;
    }

    // Main method
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        while (true) {
            int v = s.nextInt();
            if (v != -1)
                create(v);
            else
                break;
        }
        //1 2print(head);
        head=rev(head);
        print(head);

    }
}
