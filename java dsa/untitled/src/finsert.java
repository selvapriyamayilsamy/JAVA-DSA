import java.util.*;
class nod{
    int data;
    nod next;
    nod(int data){
        this.data=data;
        this.next=null;
    }
}

public class finsert {

    static nod head = null;
    static nod tail = null;

    static void create(int data) {
        nod newnode = new nod(data);
        if (head == null) {
            head = newnode;
            tail = newnode;
        } else {
            tail.next = newnode;
            tail = newnode;
        }

    }
    static void insert(int data){
        nod newnode=new nod(data);
        newnode.next=head;
        head=newnode;
        if(tail==null)
            tail=newnode;
    }
    static void print(){
        nod temp= head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    public static void main(String[]args){
        Scanner s =new Scanner(System.in);
        int n=s.nextInt();
        for(int i=0;i<n;i++){
            int data=s.nextInt();
            create(data);
        }
        int ele=s.nextInt();
        insert(ele);
        print();
    }
}

