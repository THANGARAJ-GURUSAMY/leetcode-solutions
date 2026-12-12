class Solution {
    private void solve(int idx, String s, StringBuilder l, List<String> ans) {

        if(idx == s.length()) {
            ans.add(l.toString());
            return;
        }

        char ch = s.charAt(idx);

        if(Character.isLetter(ch)) {


            l.append(Character.toLowerCase(ch));
            solve(idx + 1, s, l, ans);
            l.deleteCharAt(l.length() - 1);

            l.append(Character.toUpperCase(ch));
            solve(idx + 1, s, l, ans);
            l.deleteCharAt(l.length() - 1);

        } else {

            l.append(ch);
            solve(idx + 1, s, l, ans);
            l.deleteCharAt(l.length() - 1);
        }
    }

    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();

        solve(0, s, new StringBuilder(), ans);

        return ans;
    }
}