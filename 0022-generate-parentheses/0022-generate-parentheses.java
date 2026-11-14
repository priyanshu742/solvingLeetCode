class Solution 
{
    public List<String> generateParenthesis(int n) 
    {
        List<String> result=new ArrayList<>();
        StringBuilder str=new StringBuilder();
        generateAllCombinations(n,0,0,str,result);
        return result;
    }
    public void generateAllCombinations(int n,int openN,int closeN,StringBuilder str,List<String> result)
    {
        if(openN==n && closeN==n)
        {
            result.add(new String(str));
            return ;
        }
        if(openN<n)
        {
            str.append('(');
            generateAllCombinations(n,openN+1,closeN,str,result);
            str.deleteCharAt(str.length()-1);
        }
        if(closeN<openN)
        {
            str.append(')');
            generateAllCombinations(n,openN,closeN+1,str,result);
            str.deleteCharAt(str.length()-1);
        }
    }
}