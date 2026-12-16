/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
class Solution 
{
    public boolean hasCycle(ListNode head) 
    {
        Map<ListNode,Integer> hash=new HashMap<>();
        ListNode temp=head;
        while(temp!=null)
        {
            hash.put(temp,hash.getOrDefault(temp,0)+1);
            if(hash.get(temp)>=2)
            {
                return true;
            }
            temp=temp.next;
           
        }
        return false;

    }
}