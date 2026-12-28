
class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        rec(1, k, n, list, ans);

        return ans;
    }
    public void rec(int start, int k, int n, List<Integer> list,
                    List<List<Integer>> ans) {

        if (list.size() == k) {
            if (n == 0) {
                ans.add(new ArrayList<>(list));
            }
            return;
        }
        for (int i = start; i <= 9; i++) {
            if (i > n) {
                break;
            }

            list.add(i);

            rec(i + 1, k, n - i, list, ans);

            list.remove(list.size() - 1);
        }
    }
}
