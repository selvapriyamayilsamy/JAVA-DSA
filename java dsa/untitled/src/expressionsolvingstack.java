import java.util.*;
class Stack {
    int top;
    int size;
    int[] a;
    Stack(int size) {
        this.size = size;
        this.a = new int[size];
        top = -1;
    }
    int peek() {
        if (top == -1) {
//            System.out.println("Stack is empty");
            return -1;
        }
        return a[top];
    }
    int pop() {
        if (top == -1) {
//            System.out.println("Underflow");
            return -1;
        }
        return a[top--];
    }
    void push(int data) {
        if (top == a.length - 1) {
//            System.out.println("Overflow");
            return;
        }
        a[++top] = data;
    }
    boolean isEmpty() {
        return top == -1;
    }
    boolean isFull() {
        return top == size - 1;
    }
    void display() {
        if (top == -1) {
//            System.out.println("Stack is empty");
            return;
        }
        for (int i = 0; i <= top; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
}
public class expressionsolvingstack {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int size=s.nextInt();
        s.nextLine();
        String exp = s.nextLine();
        Stack stack = new Stack(size);
        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);
            if (Character.isDigit(ch)) {
                stack.push(ch - '0');
            } else {
                int val2 = stack.pop();
                int val1 = stack.pop();
                switch (ch) {
                    case '+': stack.push(val1 + val2); break;
                    case '-': stack.push(val1 - val2); break;
                    case '*': stack.push(val1 * val2); break;
                    case '/': stack.push(val1 / val2); break;
                }
            }
        }System.out.println( stack.peek());
    }
}