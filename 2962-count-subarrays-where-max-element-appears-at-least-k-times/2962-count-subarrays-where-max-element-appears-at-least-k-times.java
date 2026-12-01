class Solution {
    public long countSubarrays(int[] nums, int k) {
        int max=0;
        for(int t:nums)
        {
            max=Math.max(max,t);
        }
        long count=0;
        long ans=0;
        int i=0;
        for(int j=0;j<nums.length;j++)
        {
            if(nums[j]==max)
            {
                count++;
            }
            while(count>=k)
            {
                ans+=nums.length-j;
                if(nums[i]==max)
                {
                    count--;
                }
                i++;

            }
        }
        return ans;

    }
}