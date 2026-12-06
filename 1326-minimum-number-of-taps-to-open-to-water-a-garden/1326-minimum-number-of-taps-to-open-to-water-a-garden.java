class Solution {
    public int minTaps(int n, int[] ranges) {
        int[][] clips = new int[n + 1][2];

        for (int i = 0; i <= n; i++) {
            clips[i][0] = Math.max(0, i - ranges[i]);
            clips[i][1] = Math.min(n, i + ranges[i]);
        }

        Arrays.sort(clips, (a,b) -> Integer.compare(a[0],b[0]));

        int c = 0;
        int r = 0;
        int i = 0;

        while (r < n) {
            int far = r;

            while (i < clips.length && clips[i][0] <= r) {
                far = Math.max(far, clips[i][1]);
                i++;
            }

            if (far == r) {
                return -1;
            }

            c++;
            r = far;
        }

        return c;
    }
}