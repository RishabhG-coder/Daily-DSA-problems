class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head.next == null) {
            return null;
        }
        int sz = 0;
        ListNode curr = head;
        while (curr != null) {
            curr = curr.next;
            sz++;
        }
        if (sz == n) {
            return head.next;
        }
        int idx = sz - n;
        ListNode prev = head;
        int i = 1;
        while (i != idx) {
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return head;
    }
}