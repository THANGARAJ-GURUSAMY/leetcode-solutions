
class Solution {
    public int countVowelPermutation(int n) {
        int mod = 1000000007;

        long a = 1;
        long e = 1;
        long i = 1;
        long o = 1;
        long u = 1;

        for(int j = 2; j <= n; j++) {

            long na = (e + i + u) % mod;
            long ne = (a + i) % mod;
            long ni = (e + o) % mod;
            long no = i;
            long nu = (i + o) % mod;

            a = na;
            e = ne;
            i = ni;
            o = no;
            u = nu;
        }

        return (int)((a + e + i + o + u) % mod);
    }
}
