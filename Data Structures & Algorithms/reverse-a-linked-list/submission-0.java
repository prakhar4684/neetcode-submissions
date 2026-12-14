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
    public ListNode reverseList(ListNode head) {
        if(head==null || head.next==null )return head;
        ListNode pre=null,curr=head,nxt=head.next;
        while(curr!=null  ){
            nxt=curr.next;
            curr.next=pre; 
             pre=curr;
            curr=nxt;
        }
        return pre; 
    }
}
