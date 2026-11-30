class Solution 
{
    public List<List<Integer>> combinationSum2(int[] candidates, int target) 
    {
        Arrays.sort(candidates);
        List<Integer> currentSet=new ArrayList<>();
        List<List<Integer>> powerSet=new ArrayList<>();
        generator(candidates,target,currentSet,powerSet,0);
        return powerSet;
    }
    public void generator(int []candidates,int target,List<Integer> currentSet,List<List<Integer>> powerSet,int index)
    {
        if(index==candidates.length || target<0)
        {
            if(target==0)
            {
                powerSet.add(new ArrayList<>(currentSet));
            }
            return ;
        }
        currentSet.add(candidates[index]);
        generator(candidates,target-candidates[index],currentSet,powerSet,index+1);
        currentSet.remove(currentSet.size()-1);
        while(index<candidates.length-1 && candidates[index]==candidates[index+1])
        {
            index++;
        }
        generator(candidates,target,currentSet,powerSet,index+1);
    }
}