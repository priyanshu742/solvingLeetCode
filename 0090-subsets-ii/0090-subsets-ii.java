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
        if(index==nums.length)
        {
            powerSet.add(new ArrayList<>(currentSet));
            return ;
        }
        currentSet.add(nums[index]);
        generator(nums,currentSet,powerSet,index+1);
        currentSet.remove(currentSet.size()-1);
        while(index<nums.length-1 && nums[index]==nums[index+1])
        {
            index++;
        }
        generator(nums,currentSet,powerSet,index+1);
    }
}