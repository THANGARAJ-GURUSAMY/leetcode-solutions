class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] p=new long[nums.length];
        long sum=0;
        int c=1;
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
            long d=sum/c;
            p[i]=d;
            c++;
        }
        long[] s=new long[nums.length];
        s[nums.length-1]=0;
        c=1;
        sum=0;
        for(int i=nums.length-2;i>=0;i--)
        {
            sum+=nums[i+1];
            long d=sum/c;
            s[i]=d;
            c++;
        }
        long min=Long.MAX_VALUE;
        int pos=-1;
        for(int i=0;i<nums.length;i++)
        {
            long d=Math.abs(p[i]-s[i]);
            if(d<min)
            {
                min=d;
                pos=i;
            }
        }
        return pos;
    }
}