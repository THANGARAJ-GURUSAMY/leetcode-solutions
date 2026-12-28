
class Solution {
    public int integerBreak(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return rec(n, dp);
    }
    public static int rec(int n, int[] dp) {
        if (n == 0) {
            return 1;
        }
        if (dp[n] != -1) {
            return dp[n];
        }
        int ans = 0;
        for (int i = 1; i < n; i++) {
            int first = i;
            int second = n - i;
            ans = Math.max(ans,
                Math.max(first * second,
                         first * rec(second, dp)));
        }
        return dp[n] = ans;
    }
}
