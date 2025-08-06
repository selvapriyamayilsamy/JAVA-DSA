//Given a string s, remove duplicate letters so that every letter appears once and only once. You must ensure your result is in the smallest order among all possible results.
//    Example 1:
//    Input: s = "bcabc"
//    Output: "ABC"
//    Example 2:
//    Input: cbacdcbc
//    Output: abcd
//    Sample test cases :
//    Input 1 :
//    bcabc
//    Output 1 :
//    abc
//    Input 2 :
//    cbacdcbc
//    Output 2 :
//    abcd
//// You are using Java-17version
//import java.util.*;
//public class Main{
//    public static void main(String[]args){
//        Scanner s = new Scanner(System.in);
//        String st=s.nextLine();
//        Set<Character>hs=new HashSet<>();
//        for(int i=0;i<st.length();i++){
//            char c=st.charAt(i);
//            hs.add(c);
//        }
//        List<Character>l=new ArrayList<>();
//        for(char f:hs){
//            l.add(f);
//        }
//        Collections.sort(l);
//        for(char g:l)
//            System.out.print(g);
//    }
//}


//next
//Sharon is fascinated by palindromes and wants to find the length of the longest palindromic substring in a given string.
//Write a program for Sharon that takes a string as input and outputs the length of the longest palindromic substring.
//Example
//Input:
//bananas
//Output:
//        5
//Sample test cases :
//Input 1 :
//bananas
//Output 1 :
//        5
//Input 2 :
//acacacab
//Output 2 :
//        7
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String s = sc.nextLine();
//        int maxLength = 1;
//        int n = s.length();
//
//        for (int i = 0; i < n; i++) {
//            // Check for odd-length palindrome
//            int left = i;
//            int right = i;
//            while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
//                int length = right - left + 1;
//                if (length > maxLength) {
//                    maxLength = length;
//                }
//                left--;
//                right++;
//            }
//
//            // Check for even-length palindrome
//            left = i;
//            right = i + 1;
//            while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
//                int length = right - left + 1;
//                if (length > maxLength) {
//                    maxLength = length;
//                }
//                left--;
//                right++;
//            }
//        }
//
//        System.out.println(maxLength);
//    }
//}


///another
//Given two strings, word1, and word2, return the minimum number of operations required to convert word1 to word2.
//You have the following three operations permitted on a word:
//Insert a character
//Delete a character
//Replace a character
//Example 1
//Input:
//horse
//   ros
//Output:
//   3
//Explanation:
//horse -> rorse (replace 'h' with 'r')
//rorse -> rose (remove 'r')
//rose -> ros (remove 'e')
//Input:
//intention
//        execution
//Output:
//        5
//Explanation:
//intention -> inention (remove 't')
//inention -> enention (replace 'i' with 'e')
//enention -> exention (replace 'n' with 'x')
//exention -> exection (replace 'n' with 'c')
//exection -> execution (insert 'u')
//Input 1 :
//horse
//        ros
//Output 1 :
//        3
//Input 2 :
//intention
//        execution
//Output 2 :
//        5
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String word1 = sc.nextLine();
//        String word2 = sc.nextLine();
//
//        int m = word1.length();
//        int n = word2.length();
//
//        // Create DP table
//        int[][] dp = new int[m + 1][n + 1];
//
//        // Initialize base cases
//        for (int i = 0; i <= m; i++) {
//            dp[i][0] = i;  // Delete all characters
//        }
//        for (int j = 0; j <= n; j++) {
//            dp[0][j] = j;  // Insert all characters
//        }
//
//        // Fill the table
//        for (int i = 1; i <= m; i++) {
//            for (int j = 1; j <= n; j++) {
//                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
//                    dp[i][j] = dp[i - 1][j - 1];  // Characters match, no operation needed
//                } else {
//                    int insert = dp[i][j - 1];
//                    int delete = dp[i - 1][j];
//                    int replace = dp[i - 1][j - 1];
//                    dp[i][j] = 1 + Math.min(insert, Math.min(delete, replace));
//                }
//            }
//        }
//
//        System.out.println(dp[m][n]);
//    }
//}
