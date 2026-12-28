class Solution {
    public int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target + 1];
        Arrays.fill(dp, -1);

        return rec(nums, target, dp);
    }
    public static int rec(int[] nums, int sum, int[] dp) {

        if (sum == 0) {
            return 1;
        }
        if (dp[sum] != -1) {
            return dp[sum];
        }
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] <= sum) {
                ans += rec(nums, sum - nums[i], dp);
            }
        }
        return dp[sum] = ans;
    }
}
