import java.util.*;
public class queuebasic {
    int rear=-1;
    int front=-1;
    int a[]=new int[5];
    public static void main(String[]args){
        queuebasic r= new queuebasic();
        r.enqueue(1);
        r.enqueue(2);
        r.enqueue(10);
        r.enqueue(12);
        //r.display();
        r.dequeue();
       // r.display();
        r.peek();
       r.display();
    }//insert the data using the enqueue operation
    public void enqueue(int data){
        if(rear==a.length)
            System.out.println("queueu is full");
        else if(rear==-1&&front==-1) {
            front++;
            rear++;
            a[rear] = data;
        }
        else{
            rear++;
            a[rear]=data;
        }
    }
    public void dequeue(){
        if(rear==-1&&front==-1)
            System.out.println("queue is empty ");
       // front++;
        System.out.println(a[front]);
        front++;

    }
    public void peek(){
        if(rear==-1&&front==-1)
            System.out.println("queue is empty ");
        System.out.println(a[front]);
    }
    public void display(){
        if(rear==-1&&front==-1)
            System.out.println("queue is empty ");
        else{
            for(int i=front;i<=rear;i++){
                System.out.print(a[i]+" ");
            }
        }
    }
    //output
    //1 is dequeue elemnet
    //2 is peak element
    //2 10 12 the elemnt in queue
}
