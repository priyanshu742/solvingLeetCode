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
class Solution 
{
    public ListNode deleteMiddle(ListNode head) 
    {
        // optimal
        if(head==null || head.next==null) // if the LL is empty or has one node
        {
            return null;
        }
        ListNode slow=head;  // moves one step
        ListNode fast=head;  // moves two step
        fast=head.next.next; // skipping the first iteration for slow to stop one node before midddle node 
        while(fast!=null && fast.next!=null) // traverses until the fastpointer reaches the last node(in odd LL) or null(in even LL) and slowPointer reaches one node before middle node
        {
            slow=slow.next; // one step
            fast=fast.next.next; // two steps
        }
        ListNode midDelNode=slow.next; // middleNode
        slow.next=midDelNode.next;  // connecting the backNode to the front node
        midDelNode.next=null; // disconnecting the deletedMiddle node(not necessary)
        return head;
    }
}