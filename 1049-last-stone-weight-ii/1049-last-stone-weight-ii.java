class Solution {
    public int lastStoneWeightII(int[] stones) {
        int tot=0;
        for(int t:stones)
        {
            tot+=t;
        }
        int sum=tot/2;
        int[][] dp=new int[stones.length][sum+1];
        for(int i=0;i<stones.length;i++)
        {
            Arrays.fill(dp[i],-1);
        }
        int ans=rec(stones.length-1,stones,sum,dp);
        return tot-2*ans;
    }
    public static int rec(int i,int[] a,int sum,int[][] dp)
    {
        if(i==0)
        {
            if(a[0]<=sum)
            {
                return a[0];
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
            p=a[i]+rec(i-1,a,sum-a[i],dp);
        }
        int np=rec(i-1,a,sum,dp);
        return dp[i][sum]=Math.max(p,np);
    }
}