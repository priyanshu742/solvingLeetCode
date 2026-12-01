class Solution 
{
    public List<List<Integer>> subsetsWithDup(int[] nums) 
    {
        Arrays.sort(nums);
        List<Integer> currentSet=new ArrayList<>();
        List<List<Integer>> powerSet=new ArrayList<>();
        generator(nums,currentSet,powerSet,0);
        return powerSet;   
    }
    public void generator(int nums[],List<Integer> currentSet,List<List<Integer>> powerSet,int index)
    {
        powerSet.add(new ArrayList<>(currentSet));
        for(int i=index;i<nums.length;i++)
        {
            if(i>index && nums[i]==nums[i-1])
            {
                continue;
            }
            currentSet.add(nums[i]);
            generator(nums,currentSet,powerSet,i+1);
            currentSet.remove(currentSet.size()-1);
        }
    }
}