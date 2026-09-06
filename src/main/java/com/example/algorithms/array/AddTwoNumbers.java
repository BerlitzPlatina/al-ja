package com.example.algorithms.array;

/* 
Input: l1 = [2,4,3], l2 = [5,6,4]
Output: [7,0,8]
Explanation: 342 + 465 = 807.
*/
public class AddTwoNumbers {
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode resultListNode = new ListNode(0);
        ListNode current = resultListNode;

        int plus = 0;
        while (l1 != null && l2 != null) {
            int total = l1.val + l2.val + plus;
            if (total > 9) {
                plus = 1;
                current.val = total - 10;
                current.next = new ListNode();
            } else {
                current.val = total;
                current.next = new ListNode();
                plus = 0;
            }
            l1 = l1.next;
            l2 = l2.next;
            current = current.next;
        }
        return resultListNode;
    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
        ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));
        ListNode l = addTwoNumbers(l1, l2);
        while (l != null) {
            System.out.println(l.val);
            l = l.next;
        }
    }

    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}
