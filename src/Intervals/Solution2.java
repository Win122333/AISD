package Intervals;

import List.ListNode;

public class Solution2 {
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Integer carry = 0;
        Integer summ = 0;
        Integer curr = 0;
            ListNode root = new ListNode();
            ListNode currNode = root;

        while (l1 != null || l2 != null) {
            int l1Val = l1 == null?0:l1.val;
            int l2Val = l2 == null?0:l2.val;

            summ = l1Val + l2Val + carry;
            if (summ != 0) {
                curr = summ % 10;
                carry = summ / 10;
            }

            currNode.val = curr;

            if (l1 != null) {
                l1 = l1.next;
            }
            if (l2 != null) {
                l2 = l2.next;
            }

            currNode.next = new ListNode(0);
            currNode = currNode.next;
        }
        return root;
    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
        ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));
        var s = addTwoNumbers(l1, l2);
        System.out.println("12");
    }
}
