
import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (int i = 0; i < pairs.size(); i++) {
            int n1 = pairs.get(i).get(0);
            int n2 = pairs.get(i).get(1);

            int p1 = find(parent, n1);
            int p2 = find(parent, n2);

            parent[p1] = p2;
        }

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);

            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).add(s.charAt(i));
        }

        char[] a = s.toCharArray();

       
        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            a[i] = map.get(root).poll();
        }

        return new String(a);
    }

    public int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}
