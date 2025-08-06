package org.example;

import java.util.*;

public class PrinttoN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        out(n);
    }
    public static void out(int n){
          if(n==1){
              System.out.print(1);
          }
          else{
              out(n-1);
              System.out.print(n+" ");
          }
    }
}
