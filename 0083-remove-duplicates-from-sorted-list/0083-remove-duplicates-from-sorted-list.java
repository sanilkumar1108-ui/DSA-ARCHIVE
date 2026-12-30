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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null) return null;
        ListNode prev = head;
        ListNode fast = head.next;
        while(fast != null){
            if(prev.val == fast.val){
                prev.next = fast.next;
                fast = prev.next;
            }else{
                prev = prev.next;
                fast = fast.next;
            }
        }
        return head;
    }
}