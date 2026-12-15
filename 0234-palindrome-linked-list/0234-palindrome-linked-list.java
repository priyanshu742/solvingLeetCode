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
    public boolean isPalindrome(ListNode head) 
    {
        if(head==null || head.next==null) // if the LL is empty or has one element
        {
            return true;
        }
        ListNode slow=head; 
        ListNode fast=head;
        while(fast.next!=null && fast.next.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode newHead=reverseLL(slow.next);
        ListNode left=head;
        ListNode right=newHead;
        while(right!=null)
        {
            if(left.val!=right.val)
            {
                reverseLL(newHead);
                return false;
            }
            right=right.next;
            left=left.next;
        }
        reverseLL(newHead);
        return true;

    }
    public ListNode reverseLL(ListNode head)
    {
        ListNode current=head;
        ListNode back=null;
        while(current!=null)
        {
            ListNode front=current.next;
            current.next=back;
            back=current;
            current=front;
        }
        return back;
    }
}