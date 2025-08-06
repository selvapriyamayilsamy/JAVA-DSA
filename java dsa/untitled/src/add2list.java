//public class add2list {
//}
///**
// * Definition for singly-linked list.
// * public class ListNode {
// *     int val;
// *     ListNode next;
// *     ListNode() {}
// *     ListNode(int val) { this.val = val; }
// *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
// * }
// */
//class Solution {
//    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
//        ListNode head = null;
//        ListNode tail = null;
//
//        // cre() is now an inner method, so it can access local head and tail
//        void cre(int val) {
//            ListNode newnode = new ListNode(val);
//            if (head == null) {
//                head = newnode;
//                tail = newnode;
//            } else {
//                tail.next = newnode;
//                tail = newnode;
//            }
//        }
//
//        int carry = 0;
//        while (l1 != null || l2 != null || carry != 0) {
//            int v1 = (l1 != null) ? l1.val : 0;
//            int v2 = (l2 != null) ? l2.val : 0;
//
//            int sum = v1 + v2 + carry;
//            int dig = sum % 10;
//            carry = sum / 10;
//
//            cre(dig);  // use the local cre() method
//
//            if (l1 != null) l1 = l1.next;
//            if (l2 != null) l2 = l2.next;
//        }
//
//        return head;
//    }
//}
