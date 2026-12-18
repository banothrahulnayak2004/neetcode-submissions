class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prevEnd = dummy;
        while (true) {
            ListNode kth = prevEnd;
            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }
            if (kth == null) {
                break;
            }
            ListNode nextStart = kth.next;
            ListNode prev = nextStart;
            ListNode curr = prevEnd.next;
            while (curr != nextStart) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            ListNode tail = prevEnd.next;
            prevEnd.next = kth;
            prevEnd = tail;
        }
        return dummy.next;
    }
}