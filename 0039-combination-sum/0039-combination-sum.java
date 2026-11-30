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
        // if all elements are decided whether to pick or not 
        if(index==candidates.length || target<0)
        {
            // if the picked elements sum is equal to target
            if(target==0)
            {
                powerSet.add(new ArrayList<>(currentSet));
            }
            return ;
        }
        // picking the same element until the sum is greater then 0
        if(candidates[index]<=target)
        {
            currentSet.add(candidates[index]);
            generator(candidates,target-candidates[index],currentSet,powerSet,index);
            currentSet.remove(currentSet.size()-1);
        }
        // not picking the element and moving to the next index
        generator(candidates,target,currentSet,powerSet,index+1);
    }
}