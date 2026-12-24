
class Solution {
    public int longestPalindromeSubseq(String s) {
        String s2 = new StringBuilder(s).reverse().toString();

        int[][] dp = new int[s.length()][s2.length()];

        for(int i = 0; i < s.length(); i++)
        {
            Arrays.fill(dp[i], -1);
        }

        return rec(s.length()-1, s2.length()-1, s, s2, dp);
    }

    public static int rec(int i, int j, String s1, String s2, int[][] dp)
    {
        if(i < 0 || j < 0)
        {
            return 0;
        }

        if(dp[i][j] != -1)
        {
            return dp[i][j];
        }

        if(s1.charAt(i) == s2.charAt(j))
        {
            return dp[i][j] = 1 + rec(i-1, j-1, s1, s2, dp);
        }

        return dp[i][j] = Math.max(
            rec(i-1, j, s1, s2, dp),
            rec(i, j-1, s1, s2, dp)
        );
    }
}
