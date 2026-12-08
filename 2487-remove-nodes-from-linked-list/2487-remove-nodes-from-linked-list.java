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
    public ListNode removeNodes(ListNode head) {
        //reverse the linked list
        head = reverse(head);
        //keep track of max value
        int max = head.val;
        ListNode curr = head;
        while(curr != null && curr.next != null){
            if(curr.next.val < max){
                curr.next = curr.next.next;
            }
            else{
                curr = curr.next;
                max = curr.val;
            }
        }
        //reverse list back
        return reverse(head);
    }
    public ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}