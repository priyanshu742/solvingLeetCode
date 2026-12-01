class Solution 
{
    public List<List<Integer>> subsetsWithDup(int[] nums) 
    {
        Arrays.sort(nums);
        List<Integer> currentSet=new ArrayList<>();
        Set<List<Integer>> powerSet=new HashSet<>();
        generator(nums,currentSet,powerSet,0);
        return (new ArrayList<>(powerSet));   
    }
    public void generator(int nums[],List<Integer> currentSet,Set<List<Integer>> powerSet,int index)
    {
        if(index==nums.length)
        {
            powerSet.add(new ArrayList<>(currentSet));
            return ;
        }
        currentSet.add(nums[index]);
        generator(nums,currentSet,powerSet,index+1);
        currentSet.remove(currentSet.size()-1);
        generator(nums,currentSet,powerSet,index+1);
    }
}