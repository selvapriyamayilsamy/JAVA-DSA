import java.util.*;
class Main
{
    int data;
    Main address;
    Main (int n)
    {
        data = n;
        address = null;
    }
}
class Merge
{
    Main head = null;
    Main temp = null;
    public void add(int data)
    {
        Main newnode = new Main(data);
        if(head == null)
        {
            head = newnode;
            temp = newnode;
        }
        else {
            temp.address = newnode;
            temp = newnode;
        }
    }
    public void merge(Merge ragavi)
    {
        if(head==null)
        {
            head = ragavi.head;//If the current list is empty (i.e., head == null),
            // then just assign ragavi's list to this one.
        }
        else {
            Main current = head;
            while(current.address!=null)
            {
                current = current.address;
                //Start from the head of your list.
                //Go to the last node using the while loop (current.address != null).
                  //  Once you're at the last node, link it to the ragavi list
                //  (current.address = ragavi.head).
            }
            current.address = ragavi.head;
        }

    }
    public void display()
    {
        Main current = head;
        while(current!=null)
        {
            System.out.print(current.data+" ");
            current = current.address;
        }
    }

    public static void main(String[]args)
    {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        Merge list =  new Merge();
        Merge list1 = new Merge();
        for(int i=0;i<n;i++)
        {
            int value = sc.nextInt();
            list.add(value);
        }
        int n1 = sc.nextInt();
        for(int i=0;i<n1;i++)
        {
            int value = sc.nextInt();
            list1.add(value);
        }
        list.display();
        System.out.println();
        list1.display();
        System.out.println();
        list.merge(list1);
        list.display();


    }
}