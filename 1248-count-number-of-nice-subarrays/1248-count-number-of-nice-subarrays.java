class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int i=0;
        int c=0;
        int c1=0;
        int ans=0;
        for(int j=0;j<nums.length;j++)
        {
            if(nums[j]%2==1)
            {
                c1++;
                c=0;
            }
            while(c1==k)
            {
                c++;
                if(nums[i]%2==1)
                {
                    c1--;
                }
                i++;
            }
            ans+=c;
        }
        return ans;
    }
}