class Solution {
    public int maxAscendingSum(int[] nums) {
        int num=nums[0];
        int max=0;
        int sum=num;
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]>num)
            {
                sum+=nums[i];
            }
            else
            {
                max=Math.max(max,sum);
                sum=nums[i];
            }
            num=nums[i];

        }
        max=Math.max(max,sum);
        return max;
    }
}