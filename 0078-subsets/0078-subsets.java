class Solution 
{
    public List<List<Integer>> subsets(int[] nums) 
    {
        List<Integer> currentSubset=new ArrayList<>();
        List<List<Integer>> powerSet=new ArrayList<>();
        generateSubsets(0,nums,currentSubset,powerSet);
        return powerSet;
    }
    public void generateSubsets(int index,int[] nums,List<Integer> currentSubset,List<List<Integer>> powerSet) 
    {
        if(index>=nums.length)
        {
            powerSet.add(new ArrayList<>(currentSubset));
            return ;
        }
        currentSubset.add(nums[index]);
        generateSubsets(index+1,nums,currentSubset,powerSet);
        currentSubset.remove(currentSubset.size()-1);
        generateSubsets(index+1,nums,currentSubset,powerSet);
    }
}