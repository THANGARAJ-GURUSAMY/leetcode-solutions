class Solution {
    public int[] maxSubsequence(int[] nums, int k) {

        PriorityQueue<int[]> p = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );

        for(int i = 0; i < nums.length; i++) {
            p.add(new int[]{nums[i], i});

            if(p.size() > k) {
                p.poll();
            }
        }

        List<int[]> l = new ArrayList<>();

        while(!p.isEmpty()) {
            l.add(p.poll());
        }


        l.sort((a, b) -> a[1] - b[1]);

        int[] ans = new int[k];

        for(int i = 0; i < k; i++) {
            ans[i] = l.get(i)[0];
        }

        return ans;
    }
}