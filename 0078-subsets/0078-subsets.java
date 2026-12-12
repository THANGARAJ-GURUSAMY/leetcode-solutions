class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> l=new ArrayList<>();
        solve(0,nums,l);
        return ans;
        
    }
    public void solve(int idx,int[] nums,List<Integer> l)
    {
        if(idx==nums.length)
        {
            ans.add(new ArrayList<>(l));
            return;
        }
        l.add(nums[idx]);
        solve(idx+1,nums,l);
        l.remove(l.size()-1);
        solve(idx+1,nums,l);
    }
}