class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int[] dp = new int[arr.length];

        Arrays.fill(dp, -1);

        return rec(0, arr, k, dp);
    }

    public static int rec(int i, int[] arr, int k, int[] dp) {

        if (i == arr.length) {
            return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }

        int maxi = 0;
        int maxAns = 0;

        for (int j = i; j < Math.min(arr.length, i + k); j++) {

            maxi = Math.max(maxi, arr[j]);

            int len = j - i + 1;

            int sum = maxi * len + rec(j + 1, arr, k, dp);

            maxAns = Math.max(maxAns, sum);
        }

        return dp[i] = maxAns;
    }
}