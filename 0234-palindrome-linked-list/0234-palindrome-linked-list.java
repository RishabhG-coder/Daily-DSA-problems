class Solution {
    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
        // 2 -> null
    }

    public ListNode findMiddle(ListNode head) {
        ListNode sp = head;
        ListNode fp = head;
        while (fp.next != null && fp.next.next != null) {
            sp = sp.next;
            fp = fp.next.next;
        }
        return sp;
    }

    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }
        ListNode middle = findMiddle(head);
        ListNode secHalfS = reverse(middle.next);
        ListNode firstHalfS = head;
        while (secHalfS != null) {
            if (firstHalfS.val != secHalfS.val) {
                return false;
            }
            firstHalfS = firstHalfS.next;
            secHalfS = secHalfS.next;
        }
        return true;
    }
}