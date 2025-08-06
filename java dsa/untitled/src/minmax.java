import java.util.*;
class nodes{
    int data;
    nodes next;
    nodes(int data){
        this.data=data;
        this.next=null;
    }
}
public class minmax {

    static nodes head=null;
    static nodes tail=null;
    static void create(int data){
        nodes newnode= new nodes(data);
        if(head==null){
            head=newnode;
            tail=newnode;
        }
        else{
            tail.next=newnode;
            tail=newnode;
        }
    }
       static void mima(){
        int min=99999;
        int max=0;
        nodes temp=head;
        while(temp!=null){
            if(temp.data>max)
                max=temp.data;
            if(temp.data<min)
                min=temp.data;
            temp=temp.next;
        }
        System.out.print("min"+min);
        System.out.println("max"+max);
       }
       public static void main(String []args){
        Scanner s = new Scanner(System.in);
        int n=s.nextInt();
        for(int i=0;i<n;i++){
            int data=s.nextInt();
            create(data);

        }
        mima();
       }
    }

