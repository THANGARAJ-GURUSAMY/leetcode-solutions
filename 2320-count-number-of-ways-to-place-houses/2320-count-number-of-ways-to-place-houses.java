class Solution {
    public int countHousePlacements(int n) {
        int mod = 1000000007;

        long prev2 = 1;
        long prev1 = 2;

        for (int i = 2; i <= n; i++) {
            long curr = (prev1 + prev2) % mod;

            prev2 = prev1;
            prev1 = curr;
        }

        return (int)((prev1 * prev1) % mod);
    }
}