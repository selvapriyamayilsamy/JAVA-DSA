
//        Problem Statement
//        Given a string s, check if it can be constructed by taking a substring and appending multiple copies of the substring together.
//        Input:
//        abab
//        Output:
//        abab
//        True
//        Explanation: It is the substring "ab" twice.
//        Input:
//        aba
//        Output:
//        aba
//        False
//        Input:
//        abcabcabcabc
//        Output:
//        abcabcabcabc
//        True
//        Explanation: It is the substring "abc" four times or the substring "abcabc" twice.
//        Input 1 :
//        abab
//        Output 1 :
//        abab
//        True
//        Input 2 :
//        aba
//        Output 2 :
//        aba
//        False
//import java.util.Scanner;
//public class day1m {
//
//        public static void main(String[] args) {
//            Scanner scanner = new Scanner(System.in);
//            String s = scanner.nextLine();
//            System.out.println(s);
//
//            boolean result = false;
//            int len = s.length();
//
//            for (int i = 1; i <= len / 2; i++) {
//                if (len % i == 0) {
//                    String sub = s.substring(0, i);
//                    StringBuilder sb = new StringBuilder();
//                    for (int j = 0; j < len / i; j++) {
//                        sb.append(sub);
//                    }
//                    if (sb.toString().equals(s)) {
//                        result = true;
//                        break;
//                    }
//                }
//            }
//
//            System.out.println(result);
//        }
//    }
//explanation fro this program
//boolean result = false;
//This variable will become true if we find a repeating pattern.
//int len = s.length();
//Get the length of the input string.
//For example, if s = "abab", then len = 4
//🔁 Try all possible substring sizes
//        for (int i = 1; i <= len / 2; i++) {
//Try substring sizes from 1 up to half the string. Because a repeating pattern must be smaller than the whole string.
//        For abab, we’ll try:
//i = 1 → substring "a"
//i = 2 → substring "ab"
//            if (len % i == 0) {
//Only continue if the total length can be divided by i. Example: length 4 can be divided evenly by 2.
//String sub = s.substring(0, i);
//Take the first i characters as a possible repeating substring.
//        If i = 2, sub = s.substring(0, 2) → "ab"
//StringBuilder sb = new StringBuilder();
//Create an empty string to build the repeated pattern.
//                for (int j = 0; j < len / i; j++) {
//        sb.append(sub);
//                }
//Repeat the sub string and build a new string.
//        For sub = "ab" and len = 4, we do 4/2 = 2 repetitions: "ab" + "ab" → "abab"
//                if (sb.toString().equals(s)) {
//result = true;
//        break;
//        }
//If the repeated string equals the original string, we set result = true.
//
//        Then we stop checking because we already found the answer.
//        System.out.println(result);


//next program
//Sophia, an IT administrator at Tech Corp,
// is tasked with ensuring secure access for employees to
// the company’s portal. To do this, she needs to implement a
// password validation system that enforces strict password
// policies. The system must check if passwords are of adequate length, contain uppercase and lowercase characters,
// have at least one number, and include a special character.
//Sample test cases :
//Input 1 :
//Ex@1234ab
//Output 1 :
//Ex@1234ab is a valid password
//Input 2 :
//Ex!!
//Output 2 :
//Ex!! is an invalid password
//Input 3 :
//Examly.io@12345678
//Output 3 :
//Examly.io@12345678 is an invalid password
//public boolean validatePassword(String password) {
//    boolean valid = true;
//    if (password.length() > 15 || password.length() < 8) {
//        valid = false;
//    }
//    String upperCaseChars = "(.*[A-Z].*)";
//    if (!password.matches(upperCaseChars)) {
//        valid = false;
//    }
//    String lowerCaseChars = "(.*[a-z].*)";
//    if (!password.matches(lowerCaseChars)) {
//        valid = false;
//    }
//    String numbers = "(.*[0-9].*)";
//    if (!password.matches(numbers)) {
//        valid = false;
//    }
//    String specialChars = "(.*[,~,!,@,#,$,%,^,&,*,(,),-,_,=,+,[,{,],},|,;,:,<,>,/,?].*$)";
//    if (!password.matches(specialChars)) {
//        valid = false;
//    }
//    return valid;
