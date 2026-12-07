
class Solution {
    public int minimumBuckets(String hamsters) {
        char[] a = hamsters.toCharArray();
        int c = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] == 'H') {
                
                if (i > 0 && a[i - 1] == 'B') {
                    continue;
                }

                if (i + 1 < a.length && a[i + 1] == '.') {
                    a[i + 1] = 'B';
                    c++;
                }

                else if (i > 0 && a[i - 1] == '.') {
                    a[i - 1] = 'B';
                    c++;
                }

                else {
                    return -1;
                }
            }
        }

        return c;
    }
}
