
class Solution {
    public ListNode partition(ListNode head, int x) {

        ListNode small = new ListNode(0);
        ListNode large = new ListNode(0);

        ListNode smallTail = small;
        ListNode largeTail = large;

        ListNode curr = head;

        while (curr != null) {

            if (curr.val < x) {
                smallTail.next = curr;
                smallTail = smallTail.next;
            }
            else {
                largeTail.next = curr;
                largeTail = largeTail.next;
            }

            curr = curr.next;
        }

        largeTail.next = null;
        smallTail.next = large.next;

        return small.next;
    }
}
