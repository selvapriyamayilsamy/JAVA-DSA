import java.util.*;
class node{
    int data;
    node next;
    node(int data){
        this.data=data;
        this.next=null;
    }
}
//the above is for crate the node
public class ldisplay {
    static node head=null;
    static node tail=null;
    static void create(int data)
    {
        node newnode= new node(data);
        if(head==null){
            head=newnode;
            tail=newnode;
        }
        else{
            tail.next=newnode;
            tail=newnode;
        }
    }
    //abpve create method is used to create teh linked list  and store the value and link them together
    static void display(){

        node temp=head;
        while(temp!=null){
            System.out.println(temp.data+" ");//this is used to print hte data
            System.out.println(temp.next+" ");//this will print the address of next data and for last null
            temp=temp.next;
            //the above is used to move teh data and print one by one
        }
    }
    static void sumOfList() {
        int sum = 0;
        node temp = head;
        while (temp != null) {
            sum += temp.data;
            temp = temp.next;
        }
        System.out.println("Sum: " + sum);
    }

    public static void main(String[]args){
        Scanner s= new Scanner(System.in);
        int n=s.nextInt();
        for(int i=0;i<n;i++){
            int data=s.nextInt();
            create(data);//this will create the linked list data
        }
        System.out.println("linked list");
        display();
        sumOfList();
    }
}

