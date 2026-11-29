class Solution {
    public int longestSubarray(int[] nums) {
        int i=0;
        int max=0;
        int c=0;
        for(int j=0;j<nums.length;j++)
        {
            if(nums[j]==0)
            {
                c++;
            }
            while(c>1)
            {
                if(nums[i]==0)
                {
                    c--;
                }
                i++;
            }
            max=Math.max(max,j-i);
        }
        return max;
    }
}