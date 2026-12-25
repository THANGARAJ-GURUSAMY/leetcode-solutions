class Solution {
    int mod = 1000000007;

    public int profitableSchemes(int n, int minProfit,
                                 int[] group, int[] profit) {

        int[][][] dp = new int[group.length][n+1][minProfit+1];

        for(int i = 0; i < group.length; i++) {
            for(int j = 0; j <= n; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }

        return rec(group.length-1, n, minProfit, group, profit, dp);
    }

    public int rec(int i, int n, int minProfit,
                   int[] group, int[] profit, int[][][] dp) {

        if(i == 0) {

            int ans = 0;

            if(minProfit == 0) {
                ans = 1;
            }

            if(n >= group[0] &&
               Math.max(0, minProfit-profit[0]) == 0) {
                ans++;
            }

            return ans;
        }

        if(dp[i][n][minProfit] != -1) {
            return dp[i][n][minProfit];
        }

        int notPick = rec(i-1, n, minProfit,
                          group, profit, dp);

        int pick = 0;

        if(group[i] <= n) {
            pick = rec(i-1, n-group[i],
                       Math.max(0, minProfit-profit[i]),
                       group, profit, dp);
        }

        return dp[i][n][minProfit] = (pick + notPick) % mod;
    }
}