class Solution 
{
    public List<List<String>> partition(String s) 
    {
        List<String> currentSet=new ArrayList<>();
        List<List<String>> powerSet=new ArrayList<>();
        generator(s,currentSet,powerSet,0);
        return powerSet;
    }
    public void generator(String s,List<String> currentSet,List<List<String>> powerSet,int index)
    {
        if(index==s.length())
        {
            powerSet.add(new ArrayList<>(currentSet));
            return ;
        }
        for(int i=index;i<s.length();i++)
        {
            if(isPalindrome(s,index,i))
            {
                currentSet.add(s.substring(index,i+1));
                generator(s,currentSet,powerSet,i+1);
                currentSet.remove(currentSet.size()-1);
            }
        }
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