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
    public ListNode mergeTwoLists(ListNode p, ListNode q) {
             if(p==null || q==null) return p==null?q:p;
             ListNode d=new ListNode(0),c=null;
             c=d;
             while(p!=null && q!=null){
                if(p.val<=q.val){
                    d.next=p;
                     p=p.next;
                     d=d.next;
                }
                else{
                    d.next=q;
                    q=q.next;
                    d=d.next;
                }
             } 
             while(p!=null){
                 d.next=p;
                     p=p.next;
                    d=d.next; 
             }
             while(q!=null){
                d.next=q;
                    q=q.next;
                    d=d.next;
             }
            return c.next;
    }
}