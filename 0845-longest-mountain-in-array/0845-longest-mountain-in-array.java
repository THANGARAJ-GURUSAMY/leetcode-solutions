class Solution {
    public int longestMountain(int[] arr) {

        int n = arr.length;
        int max = 0;
        int i = 0;

        while (i < n - 1) {

            int j = i;

            while (j < n - 1 && arr[j] < arr[j + 1]) {
                j++;
            }

            if (j == i) {
                i++;
                continue;
            }
            int peak = j;

            while (j < n - 1 && arr[j] > arr[j + 1]) {
                j++;
            }
            if (j > peak) {
                max = Math.max(max, j - i + 1);
            }

            i = Math.max(j, i + 1);
        }

        return max;
    }
}