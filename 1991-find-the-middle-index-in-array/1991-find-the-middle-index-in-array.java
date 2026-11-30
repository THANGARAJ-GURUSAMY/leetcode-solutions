class Solution {
    public int findMiddleIndex(int[] nums) {
        int[] p=new int[nums.length];
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
            p[i]=sum;
        }
        int ans=-1;
        for(int i=0;i<nums.length;i++)
        {
            int l=0,r=0;
            if(i!=0)
            {
                l=p[i-1];
            }
            r=p[nums.length-1]-p[i];
            if(l==r)
            {
                ans=i;
                break;
            }
        }
        return ans;
    }
}