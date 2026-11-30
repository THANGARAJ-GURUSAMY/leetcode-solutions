class Solution {
    public int waysToSplitArray(int[] nums) {
        long[] p=new long[nums.length];
        long sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
            p[i]=sum;
        }
        long[] s=new long[nums.length];
        s[nums.length-1]=nums[nums.length-1];
        for(int i=nums.length-2;i>=0;i--)
        {
            s[i]=s[i+1]+nums[i];
        }
        int c=0;
        for(int i=0;i<nums.length-1;i++)
        {
            long p1=p[i];
            long p2=s[i+1];
            if(p1>=p2)
            {
                c++;
            }
        }
        return c;
    }
}