package org.example;

import java.sql.SQLOutput;
import java.util.*;

public class PrintRevtoN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        rev(n);
    }
    public static void rev(int n){
        if(n==1){
            System.out.print(1);
        }
        else{
            System.out.print(n+" ");
            rev(n-1);
        }
    }
}
