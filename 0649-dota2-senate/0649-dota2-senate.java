class Solution {
    public String predictPartyVictory(String senate) {
        Queue<Integer> r = new LinkedList<>();
        Queue<Integer> d = new LinkedList<>();

        int n = senate.length();

        for (int i = 0; i < n; i++) {
            if (senate.charAt(i) == 'R') {
                r.add(i);
            } else {
                d.add(i);
            }
        }

        while (!r.isEmpty() && !d.isEmpty()) {
            int x = r.poll();
            int y = d.poll();

            if (x < y) {
                r.add(x + n);
            } else {
                d.add(y + n);
            }
        }

        if (r.isEmpty()) {
            return "Dire";
        }

        return "Radiant";
    }
}