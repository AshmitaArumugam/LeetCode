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
        if(head==null)
        {
            return head;
        }
        ListNode curr=head;
        ListNode nex=curr.next;
        while(nex!=null)
        {
            if(curr.val==nex.val)
            {
                curr.next=nex.next;
                nex=curr.next;
            }
            else
            {
                curr=nex;
                nex=nex.next;
            }  
        }
        return head;
    }
}