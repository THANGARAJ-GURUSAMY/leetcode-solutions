class Solution {
    public boolean canPartition(int[] nums) {
        int tot=0;
        for(int t:nums)
        {
            tot+=t;
        }
        if(tot%2!=0)
        {
            return false;
        }
        int sum=tot/2;
        int[][] dp=new int[nums.length][sum+1];
        for(int i=0;i<nums.length;i++)
        {
            Arrays.fill(dp[i],-1);
        }
        return rec(0,nums,sum,dp)==1;
    }
    public static int rec(int i,int[] a,int sum,int[][] dp)
    {
        if(i==a.length)
        {
            if(sum==0)
            {
                return 1;
            }
            return 0;
        }
        if(dp[i][sum]!=-1)
        {
            return dp[i][sum];
        }
        int p=0;
        if(a[i]<=sum)
        {
            p=rec(i+1,a,sum-a[i],dp);
        }
        int np=rec(i+1,a,sum,dp);
        return dp[i][sum]=(p==1||np==1)?1:0;
    }
}