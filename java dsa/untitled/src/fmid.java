import java.util.Scanner;
class nod1{
    int data;
    nod1 next;
    nod1(int data){
        this.data=data;
        this.next=null;
    }
}
public class fmid {

    static nod1 head = null;
    static nod1 tail = null;
    static void create(int data) {
        nod1 newnode = new nod1(data);
        if (head == null) {
            head = newnode;
            tail = newnode;
        } else {
            tail.next = newnode;
            tail = newnode;
        }
    }


    static void midfind(){// if we have 2 mid it will return 1st mid
        nod1 slow=head;
        nod1 fast= head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast = fast.next.next;
        }
        System.out.print(slow.data);
    }

    static void mid2(){//this will print when we have 2 value it will orint the 1st value in mid
            nod1 slow=head;
            nod1 fast=head;
            while(fast!=null &&fast.next!=null){
                slow=slow.next;
                fast=fast.next.next;
            }
            System.out.print(slow.data);
        }

    static void print() {
        nod1 temp =head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        while(true){
            int v=s.nextInt();
            if (v!=-1)
                create(v);
            else
                break;
        }
        if(head!=null)
        midfind();
        else
            System.out.println("emty");
      //  print();
    }
}
