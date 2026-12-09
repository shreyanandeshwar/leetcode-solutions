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
    public ListNode modifiedList(int[] nums, ListNode head) {
        //add elements to set
        Set<Integer> set = new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        //create dummy node bcz if 1st node has to be deleted
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode curr = dummy;
        //check value and remove if present
        while(curr.next != null){
            if(set.contains(curr.next.val)){
                curr.next = curr.next.next;
            }
            else{
                curr = curr.next;
            }
        }
        return dummy.next;
    }
}