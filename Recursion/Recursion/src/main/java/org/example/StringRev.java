package org.example;

import java.util.*;

public class StringRev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        rev(s,0,s.length()-1);
    }
    public static void rev(String s,int start, int end) {
        if (start <= end) {
            rev(s, start + 1, end);
            System.out.print(s.charAt(start));
        }
    }
}
