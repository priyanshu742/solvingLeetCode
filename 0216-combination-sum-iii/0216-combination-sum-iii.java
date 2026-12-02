class Solution 
{
    public List<List<Integer>> combinationSum3(int k, int n) 
    {
        List<Integer> currentSet=new ArrayList<>();
        List<List<Integer>> powerSet=new ArrayList<>();
        generator(k,n,currentSet,powerSet,1);
        return powerSet;
    }
    public void generator(int k,int n,List<Integer> currentSet,List<List<Integer>> powerSet,int num)
    {
        if(currentSet.size()==k)
        {
            if(n==0)
            {
                powerSet.add(new ArrayList<>(currentSet));
            }
            return ;
        }
        if(num>9 || n<num)
        {
            return ;
        }
        currentSet.add(num);
        generator(k,n-num,currentSet,powerSet,num+1);
        currentSet.remove(currentSet.size()-1);
        generator(k,n,currentSet,powerSet,num+1);
    }
}
