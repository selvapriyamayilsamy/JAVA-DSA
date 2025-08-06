//import java.util.*;
//class noded{
//    int data;
//    noded next;
//    noded(int data){
//        this.data=data;
//        this.next=null;
//    }
//}
//public class stacklinkedlsit {
//
//    //the above is for crate the node
//    public class stack {
//        static noded head=null;
//        static noded tail=null;
//        static void push(int data)
//        {
//            noded newnode= new noded(data);
//            if(head==null){
//                head=newnode;
//                tail=newnode;
//            }
//            else{
//                newnode.next=head;
//                head=newnode;
//            }
//        }
//        static void pop(){
//            if(head==null)
//                return;
//            System.out.println(head.data);
//            head=head.next;
//        }
//        static void display(){
//            if(head==null)
//                return;
//            noded temp = head;
//            while (temp != null) {
//                System.out.print(temp.data + " ");
//                temp = temp.next;
//            }
//            System.out.println();
//        }
//    }
//        public static void main(String[]args){
//            Scanner s= new Scanner(System.in);
//            while(true){
//                int v=s.nextInt();
//                if(v!=1)
//                Stack.push(v);
//                else break;
//            }
//            ///  this not understadn todya to
//
//        }
//    }
