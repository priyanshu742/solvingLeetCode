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
        if(head==null || head.next==null) // if the LL is empty or has one node
        {
            return null;
        }
        int count=0; // counts the length of LL
        ListNode temp=head; // iterator
        while(temp!=null) // travereses the entire LL
        {
            count++;
            temp=temp.next;
        }
        int mid=count/2; // node before the middleNode
        temp=head; // reinitialising
        while(temp!=null)
        {
            mid--;
            if(mid==0) // node before the middleNode
            {
                ListNode midDelNode=temp.next; // deletedMiddle
                temp.next=midDelNode.next; // connecting the backNode to the front node
                midDelNode.next=null; // disconnecting the deletedMiddle node(not necessary)
                break;
            }
            temp=temp.next;
        }
        return head;
    }
}