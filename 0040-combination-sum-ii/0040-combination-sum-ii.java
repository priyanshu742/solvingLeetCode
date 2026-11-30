class Solution 
{
    public List<List<Integer>> combinationSum2(int[] candidates, int target) 
    {
        // better with recursion
        Arrays.sort(candidates);
        List<Integer> currentSet=new ArrayList<>();
        List<List<Integer>> powerSet=new ArrayList<>();
        generator(candidates,target,currentSet,powerSet,0);
        return powerSet;
    }
    public void generator(int []candidates,int target,List<Integer> currentSet,List<List<Integer>> powerSet,int index)
    {
        if(index==candidates.length || target<=0)
        {
            if(target==0)
            {
                powerSet.add(new ArrayList<>(currentSet));
            }
            return ;
        }
        for(int i=index;i<candidates.length;i++)
        {
            if(i>index && candidates[i]==candidates[i-1])
            {
                continue;
            }
            if(candidates[i]>target)
            {
                break;
            }
            currentSet.add(candidates[i]);
            generator(candidates,target-candidates[i],currentSet,powerSet,i+1);
            currentSet.remove(currentSet.size()-1);
        }
    }
}