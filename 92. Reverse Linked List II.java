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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        dummy.next = head;
        for(int i = 1;i<left;i++){
            temp = temp.next;
        }
        ListNode tail = temp ;
        ListNode head2 = temp.next;
        temp =dummy;
        for(int i = 1;i<=right;i++){
            temp = temp.next;
        }
        ListNode tail2  = temp;
        ListNode head3 = temp.next;
        tail.next = null ;
        tail2.next = null;
        reverse(head2);
        tail.next = tail2;
        head2.next = head3;
        return dummy.next;
    }
    public ListNode reverse (ListNode head){
        ListNode prev = new ListNode(-1);
        ListNode curr = new ListNode(-1);
        ListNode fwd = new ListNode(-1);
        prev = null;
        curr = head;
        fwd = head;
        while(curr != null){
            fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;
        }
        return prev;
    }
}
