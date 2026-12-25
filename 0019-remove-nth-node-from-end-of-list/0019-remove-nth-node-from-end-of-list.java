/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        int size = 0;
        ListNode curr = head;
        while (curr != null) {
            size++;
            curr = curr.next;
        }
        int k = (size + 1) - n;
        if (k == 1) {
            head = head.next;
            return head;
        }
        curr = head;
        for (int i = 1; i <= (k - 2); i++) {
            curr = curr.next;
        }
        curr.next = curr.next.next;
        return head;
    }
}