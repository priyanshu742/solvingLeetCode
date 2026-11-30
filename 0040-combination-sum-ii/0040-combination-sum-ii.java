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
        // if all the elements are decided whether to pick or not or if the sum has exceeded the target
        if(index==candidates.length || target<=0)
        {
            if(target==0)
            {
                powerSet.add(new ArrayList<>(currentSet));
            }
            return ;
        }
        // picking up a element
        currentSet.add(candidates[index]);
        generator(candidates,target-candidates[index],currentSet,powerSet,index+1);
        // not picking up a element
        currentSet.remove(currentSet.size()-1);
        // skipping those elements who are same with first element to avoid duplicates
        while(index<candidates.length-1 && candidates[index]==candidates[index+1])
        {
            index++;
        }
        generator(candidates,target,currentSet,powerSet,index+1);
    }
}