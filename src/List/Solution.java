package List;

class Solution {
    public static ListNode removeNthFromEnd1(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode fast = dummy;
        ListNode slow = dummy;

        //перемещаем fast на начальную позицию
        for(int i = 0; i < n + 1; i++) {
            fast = fast.next;
        }
        //на необходимом смещении идем до конца списка и получаем в slow prev ноду перед нужной для удаления
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }

    public static ListNode removeNthFromEnd2(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        int len = 1;

        ListNode curr = dummy;
        while (curr.next != null) {
            curr = curr.next;
            len++;
        }
        curr = dummy;
        for (int i = 0; i < len - n - 1; i++) {
            curr = curr.next;
        }
        curr.next = curr.next.next;

        return dummy.next;
    }
    public static boolean isPalindrome(ListNode head) {
        ListNode toCompare = reverse(middle(head));
        ListNode curr = head;
        while (toCompare != null) {
            if(toCompare.val != curr.val) {
                return false;
            }
            toCompare = toCompare.next;
            curr = curr.next;
        }
        return true;
    }
    private static ListNode reverse(ListNode node) {
        ListNode pr = null;
        ListNode tmp = null;
        ListNode curr = node;

        while(curr != null) {
            tmp = pr;
            pr = curr;
            curr = curr.next;
            pr.next = tmp;
        }
        return pr;
    }
    private static ListNode middle(ListNode node) {
        ListNode slow = node;
        ListNode fast = node;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    private static ListNode preMid(ListNode head) {
        if (head.next == null) {
            return head;
        }
        ListNode slow = head;
        ListNode fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    private static ListNode reorder(ListNode head) {
        ListNode middle = preMid(head);
        ListNode p2 = reverse(middle.next);
        middle.next = null;
        ListNode p1 = head;
        ListNode tmp = null;

        while (p2 != null) {
            tmp = p1.next;
            p1.next = p2;
            p1 = p2;
            p2 = tmp;
        }
        return head;
    }
    private static ListNode merge(ListNode node1, ListNode node2) {
        ListNode stab = new ListNode();
        ListNode curr = stab;

        while (node1 != null && node2 != null) {
            if (getVal(node1) > getVal(node2)) {
                curr.next = node2;
                node2 = node2.next;
                curr = curr.next;
            }
            else {
                curr.next = node1;
                node1 = node1.next;
                curr = curr.next;
            }
        }
        return stab.next;
    }
    private static ListNode mergeKLists(ListNode[] lists) {
        ListNode stab = new ListNode();
        ListNode curr = stab;



        while (true) {
            int i = getNodeByVal(lists);
            if (i == -1) {
                break;
            }
            if (lists[i] != null) {
                curr.next = lists[i];
                lists[i] =  lists[i].next;
                curr = curr.next;
            }
            else {
                break;
            }
        }
        return stab.next;
    }

    private static int getNodeByVal(ListNode[] list) {
        int mnVal = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < list.length; i++) {
            if (list[i] != null && list[i].val < mnVal) {
                mnVal = list[i].val;
                minIndex = i;
            }
        }

        return minIndex;
    }
    private static Integer getVal(ListNode node) {
        if (node == null) {
            return Integer.MAX_VALUE;
        }
        else {
            return node.val;
        }
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(2, new ListNode(2, new ListNode(2))))));
        ListNode head2 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(2, new ListNode(2, new ListNode(2))))));

        head = mergeKLists(new ListNode[] {head2, head});
        for (ListNode curr = head; curr != null ; curr = curr.next) {
            System.out.print(curr.val);
        }
    }
}