package org.example;

import java.util.*;

public class CountDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        count(n,0);
    }
    public static void count(int n, int count){
        if(n>0){
            count(n/10,count+1);
        }
        else{
            System.out.print(count);
        }
    }
}
