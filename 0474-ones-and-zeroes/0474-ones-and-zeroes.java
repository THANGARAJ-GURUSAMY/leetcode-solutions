class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        int[][][] dp=new int[strs.length][m+1][n+1];
        for(int i=0;i<strs.length;i++)
        {
            for(int j=0;j<=m;j++)
            {
                Arrays.fill(dp[i][j],-1);
            }
        }
        return rec(strs.length-1,strs,m,n,dp);
    }
    public static int rec(int i,String[] strs,int m,int n,int[][][] dp)
    {
        if(i==0)
        {
            int zero=0;
            int one=0;
            for(int j=0;j<strs[0].length();j++)
            {
                if(strs[0].charAt(j)=='0')
                {
                    zero++;
                }
                else
                {
                    one++;
                }
            }
            if(zero<=m&&one<=n)
            {
                return 1;
            }
            return 0;
        }
        if(dp[i][m][n]!=-1)
        {
            return dp[i][m][n];
        }
        int zero=0;
        int one=0;
        for(int j=0;j<strs[i].length();j++)
        {
            if(strs[i].charAt(j)=='0')
            {
                zero++;
            }
            else
            {
                one++;
            }
        }
        int p=0;
        if(zero<=m&&one<=n)
        {
            p=1+rec(i-1,strs,m-zero,n-one,dp);
        }
        int np=rec(i-1,strs,m,n,dp);
        return dp[i][m][n]=Math.max(p,np);
    }
}