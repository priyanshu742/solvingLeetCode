class Solution 
{
    public List<List<Integer>> combinationSum(int[] candidates, int target) 
    {
        List<Integer> currentSet=new ArrayList<>();
        List<List<Integer>> powerSet=new ArrayList<>();
        generator(candidates,target,currentSet,powerSet,0);
        return powerSet;
    }
    public void generator(int []candidates,int target,List<Integer> currentSet,List<List<Integer>> powerSet,int index)
    {
        if(index==candidates.length)
        {
            if(target==0)
            {
                powerSet.add(new ArrayList<>(currentSet));
            }
            return ;
        }
        if(target>=0)
        {
            currentSet.add(candidates[index]);
            generator(candidates,target-candidates[index],currentSet,powerSet,index);
            currentSet.remove(currentSet.size()-1);
        }
        generator(candidates,target,currentSet,powerSet,index+1);
    }
}