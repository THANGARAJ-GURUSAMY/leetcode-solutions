
class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];

        for(int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for(int i = 0; i < requests.length; i++) {
            int u = find(parent, requests[i][0]);
            int v = find(parent, requests[i][1]);

            if(u == v) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            for(int j = 0; j < restrictions.length; j++) {
                int x = find(parent, restrictions[j][0]);
                int y = find(parent, restrictions[j][1]);

                if((x == u && y == v) || (x == v && y == u)) {
                    valid = false;
                    break;
                }
            }

            if(valid) {
                parent[u] = v;
                ans[i] = true;
            }
        }

        return ans;
    }

    public int find(int[] parent, int x) {
        if(parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}
