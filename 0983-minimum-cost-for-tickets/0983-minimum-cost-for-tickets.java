class Solution {
    public int mincostTickets(int[] days, int[] costs) {
        int[] dp=new int[days[days.length-1]+1];
        int j=0;
        for(int i=1;i<dp.length;i++)
        {
            if(j<days.length&&days[j]==i)
            {
                int one=dp[i-1]+costs[0];
                int se=dp[Math.max(0,i-7)]+costs[1];
                int th=dp[Math.max(0,i-30)]+costs[2];
                dp[i]=Math.min(one,Math.min(se,th));
                j++;
            }
            else
            {
                dp[i]=dp[i-1];
            }
        }
        return dp[days[days.length-1]];
        

    }
}