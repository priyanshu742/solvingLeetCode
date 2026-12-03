class Solution 
{
    public List<List<String>> partition(String s) 
    {
        List<String> currentSet=new ArrayList<>();
        List<List<String>> powerSet=new ArrayList<>();
        generator(s,currentSet,powerSet,0,0);
        return powerSet;
    }
    public void generator(String s,List<String> currentSet,List<List<String>> powerSet,int start,int end)
    {
        // reached the end of the string
        if(end==s.length())
        {
            // only add if the characters are cleanly partitioned (start caught up to end)
            if(start==s.length())
            {
                powerSet.add(new ArrayList<>(currentSet));
            }
            return ;
        }
        // only cut if (start,end) is a Palindrome
        if(isPalindrome(s,start,end))
        {
            currentSet.add(s.substring(start,end+1));
            generator(s,currentSet,powerSet,end+1,end+1); // start from substring
            currentSet.remove(currentSet.size()-1);
        }
        // not pick
        generator(s,currentSet,powerSet,start,end+1); 
    }
    public boolean isPalindrome(String str,int start,int end)
    {
        while(start<=end)
        {
            if(str.charAt(start)!=str.charAt(end))
            {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}