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
    public ListNode rotateRight(ListNode head, int k) 
    {
        if(head==null || head.next==null || k==0)
        { 
            return head;
        }
        int length=findLength(head);
        k=k%length;
        if(k==0)
        {
            return head;
        }
        ListNode temp=head;
        ListNode kthNode=find(head,length-k);
        if(kthNode==null)
        {
            return head;
        }
        ListNode nextNode=kthNode.next;
        kthNode.next=null;
        reverseLL(head);
        head=kthNode;
        ListNode prevLast=temp;
        ListNode tail=reverseLL(nextNode);
        prevLast.next=tail;
        return reverseLL(head);
    }
    public ListNode findTail(ListNode temp)
    {
        while(temp.next!=null)
        {
            temp=temp.next;
        }
        return temp;
    }
    public int findLength(ListNode temp)
    {
        int count=0;
        while(temp!=null)
        {
            count++;
            temp=temp.next;
        }
        return count;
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