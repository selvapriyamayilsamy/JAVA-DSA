package org.example;

import java.util.*;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String s = sc.next();
        int start = 0;
        int end = s.length()-1;
        System.out.print(isPalin(s,start,end));
    }
    public static boolean isPalin(String s, int start, int end){

        if(start>=end){
            return true;
        }
        else{
            if(s.charAt(start)==s.charAt(end)) {
                return isPalin(s, start + 1, end - 1);
            }
            else{
                return false;
            }
        }
    }
}
