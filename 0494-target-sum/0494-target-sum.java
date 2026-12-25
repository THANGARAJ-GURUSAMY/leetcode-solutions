class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int tot=0;
        for(int t:nums)
        {
            tot+=t;
        }
        if(Math.abs(target)>tot)
        {
            return 0;
        }
        if((tot+target)%2!=0)
        {
            return 0;
        }
        int sum=(target+tot)/2;
        int[][] dp=new int[nums.length][sum+1];
        for(int i=0;i<nums.length;i++)
        {
            Arrays.fill(dp[i],-1);
        }
        return rec(nums.length-1,nums,sum,dp);
    }
    public static int rec(int i,int[] a,int sum,int[][] dp)
    {
        if(i==0)
        {
            if(sum==0&&a[0]==0)
            {
                return 2;
            }
            if(sum==0||sum==a[0])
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
            p=rec(i-1,a,sum-a[i],dp);
        }
        int np=rec(i-1,a,sum,dp);
        return dp[i][sum]=p+np;
    }
}