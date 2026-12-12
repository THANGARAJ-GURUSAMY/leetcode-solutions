class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        solve(0,nums,new ArrayList<>());
        return ans;
    }
    public void solve(int idx,int[] nums,List<Integer> l)
    {
        ans.add(new ArrayList<>(l));
        for(int i=idx;i<nums.length;i++)
        {
            if(i>idx&&nums[i]==nums[i-1])
            {
                continue;
            }
            l.add(nums[i]);
            solve(i+1,nums,l);
            l.remove(l.size()-1);
        }
    }
}