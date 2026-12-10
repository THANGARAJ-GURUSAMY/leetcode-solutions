class Solution {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int tot=0;
        for(int i=0;i<nums.length;i+=2)
        {
            int t1=nums[i];
            int t2=nums[i+1];
            tot+=Math.min(t1,t2);
        }
        return tot;
    }
}