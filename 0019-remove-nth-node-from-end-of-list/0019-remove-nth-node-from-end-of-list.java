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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int c=0;
        ListNode temp=head;
        
        //find length
        while(temp!=null)
        {
            temp=temp.next;
            c++;
        }
        
        
        int len=c-n+1;

        //delete head
        if(len==1)
        {
            head=head.next;
            return head;
        }
        else
        {
            ListNode prev=head;
            int i=1;
            while(i<len-1 && prev!=null)
            {
                prev=prev.next;
                i++;
            }
            prev.next=prev.next.next;

        }
        return head;
    }
}