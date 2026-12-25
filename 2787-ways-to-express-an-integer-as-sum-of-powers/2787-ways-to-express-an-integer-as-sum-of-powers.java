class Solution {
    int mod = 1000000007;

    public int numberOfWays(int n, int x) {

        List<Integer> a = new ArrayList<>();

        for(int i = 1; ; i++) {
            long val = 1;

            for(int j = 0; j < x; j++) {
                val *= i;
                if(val > n) {
                    break;
                }
            }

            if(val > n) {
                break;
            }

            a.add((int)val);
        }

        int[][] dp = new int[a.size()][n+1];

        for(int i = 0; i < a.size(); i++) {
            Arrays.fill(dp[i], -1);
        }

        return rec(a.size()-1, a, n, dp);
    }

    public int rec(int i, List<Integer> a, int n, int[][] dp) {

        if(n == 0) {
            return 1;
        }

        if(i == 0) {
            if(n == a.get(0)) {
                return 1;
            }
            return 0;
        }

        if(dp[i][n] != -1) {
            return dp[i][n];
        }

        int notPick = rec(i-1, a, n, dp);

        int pick = 0;

        if(a.get(i) <= n) {
            pick = rec(i-1, a, n-a.get(i), dp);
        }

        return dp[i][n] = (pick + notPick) % mod;
    }
}
