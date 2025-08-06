import java.util.Scanner;
class nde1{
    int data;
    nde1 next;
    nde1(int data){
        this.data=data;
        this.next=null;
    }
}

public class loop {
    static nde1 head = null;
    static nde1 tail = null;
    static void create(int data) {
        nde1 newnode = new nde1(data);
        if (head == null) {
            head = newnode;
            tail = newnode;
        } else {
            tail.next = newnode;
            tail = newnode;
        }
    }

    static void print() {
        nde1 temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    static void loopl(){
        nde1 slow=head;
        nde1 fast= head;
        while(fast!=null &&fast.next!=null){
            slow=slow.next;
            fast = fast.next.next;
            if(slow==fast)
                System.out.println("loop detected");
        }
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        while(true){
            int v=s.nextInt();
            if(v!=-1)
                create(v);
            else
                break;
        }
        loopl();
        print();
    }
}
