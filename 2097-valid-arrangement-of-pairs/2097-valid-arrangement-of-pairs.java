
class Solution {
    Map<Integer, Stack<Integer>> map = new HashMap<>();
    List<Integer> list = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        for(int i = 0; i < pairs.length; i++) {
            int u = pairs[i][0];
            int v = pairs[i][1];

            map.putIfAbsent(u, new Stack<>());
            map.get(u).push(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];

        for(int node : out.keySet()) {
            if(out.get(node) - in.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        int[][] ans = new int[pairs.length][2];

        int j = 0;

        for(int i = list.size() - 1; i > 0; i--) {
            ans[j][0] = list.get(i);
            ans[j][1] = list.get(i - 1);
            j++;
        }

        return ans;
    }

    public void dfs(int node) {
        Stack<Integer> st = map.get(node);

        while(st != null && !st.isEmpty()) {
            int next = st.pop();
            dfs(next);
        }

        list.add(node);
    }
}
