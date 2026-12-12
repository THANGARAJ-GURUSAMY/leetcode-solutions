class Solution {
    private void solve(int idx,int[] a,int t,List<List<Integer>> ans,List<Integer> l)
    {
        if(idx==a.length)
        {
            if(t==0)
            {
                ans.add(new ArrayList<>(l));
            }
            return;
        }
        if(a[idx]<=t)
        {
            l.add(a[idx]);
            solve(idx,a,t-a[idx],ans,l);
            l.remove(l.size()-1);
        }
        solve(idx+1,a,t,ans,l);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        solve(0,candidates,target,ans,new ArrayList<>());
        return ans;
    }
}