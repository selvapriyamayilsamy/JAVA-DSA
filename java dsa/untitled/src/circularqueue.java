 import java.util.*;
    public class circularqueue {
        int rear=-1;
        int front=-1;
        int a[]=new int[5];
        public static void main(String[]args){
            circularqueue r= new circularqueue();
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
            if(front==(rear+1)%5)
                System.out.println("queueu is full");
            else if(rear==-1&&front==-1) {
                front++;
                rear++;
                a[rear] = data;
            }
            else{
                rear=(rear+1)%5;
                a[rear]=data;
            }
        }
        public void dequeue(){
            if(rear==-1&&front==-1)
                System.out.println("queue is empty ");
            else{
            System.out.println(a[front]);
            front=(front+1)%5;
            }

        }
        public void peek(){
            if(rear==-1&&front==-1)
                System.out.println("queue is empty ");
            else
            System.out.println(a[front]);
        }
        public void display(){
            if(rear==-1&&front==-1)
                System.out.println("queue is empty ");
            else{
                int i= front;
                while(i!=rear);
                {
                    System.out.println(a[i]);
                    i=(i+1)%5;
                }
                System.out.println(a[rear]);
            }
        }
    }

