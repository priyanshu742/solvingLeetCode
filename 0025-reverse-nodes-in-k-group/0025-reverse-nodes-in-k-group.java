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
    public ListNode reverseKGroup(ListNode head, int k) 
    {
        ListNode temp=head;
        ListNode prevLast=null;
        while(temp!=null)
        {
            ListNode kthNode=find(temp,k);
            if(kthNode==null)
            {
                if(prevLast!=null)
                {   
                    prevLast.next=temp;
                }
                break;
            }
            ListNode nextNode=kthNode.next;
            kthNode.next=null;
            reverseLL(temp);
            if(temp==head)
            {
                head=kthNode; 
            }
            else
            {
                prevLast.next=kthNode;
            }
            prevLast=temp;
            temp=nextNode;
        }
        return head;
    }
    public void reverseLL(ListNode head)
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
    }
    public ListNode find(ListNode temp,int k)
    {
        k--;
        while(temp!=null && k!=0)
        {
            k--;
            temp=temp.next;
        }
        return temp;
    }
}