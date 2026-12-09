
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        for (int i = 0; i < mappings.length; i++) {
            char a = mappings[i][0];
            char b = mappings[i][1];

            map[a][b] = true;
        }

        for (int i = 0; i <= s.length() - sub.length(); i++) {

            int j = 0;

            while (j < sub.length()) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b && !map[a][b]) {
                    break;
                }

                j++;
            }

            if (j == sub.length()) {
                return true;
            }
        }

        return false;
    }
}
