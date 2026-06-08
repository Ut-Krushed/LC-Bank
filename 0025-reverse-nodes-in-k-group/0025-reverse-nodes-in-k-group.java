class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode curr = head;
        int count = 0;

        // Check if at least k nodes exist
        while (curr != null && count < k) {
            curr = curr.next;
            count++;
        }

        // If we have k nodes
        if (count == k) {

            // Reverse first k nodes
            ListNode prev = reverseKGroup(curr, k); // recursive call
            ListNode current = head;

            while (count-- > 0) {
                ListNode next = current.next;
                current.next = prev;
                prev = current;
                current = next;
            }

            head = prev;
        }

        return head;
    }
}