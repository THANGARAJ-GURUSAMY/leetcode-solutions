class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp=new int[coins.length][amount+1];
        for(int i=0;i<coins.length;i++)
        {
            Arrays.fill(dp[i],-1);
        }
        return rec(0,coins,amount,dp);
    }
    public static int rec(int i,int[] coins,int k,int[][] dp)
    {
        if(i==coins.length)
        {
            if(k==0)
            {
                return 1;
            }
            return 0;
        }
        if(dp[i][k]!=-1)
        {
            return dp[i][k];
        }
        int p=0;
        if(coins[i]<=k)
        {
            p=rec(i,coins,k-coins[i],dp);
        }
        int np=rec(i+1,coins,k,dp);
        return dp[i][k]=p+np;
    }
}