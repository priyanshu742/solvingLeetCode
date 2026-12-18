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
        int length=1;
        ListNode tail=head;
        while(tail.next!=null)
        {
            length++;
            tail=tail.next;
        }
        k=k%length;
        if(k==0)
        {
            return head;
        }
        tail.next=head;
        int pos=length-k;
        ListNode newTail=find(head,pos);
        head=newTail.next;
        newTail.next=null;
        return head;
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
