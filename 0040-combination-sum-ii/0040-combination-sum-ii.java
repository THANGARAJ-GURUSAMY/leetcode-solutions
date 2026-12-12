class Solution {
    private void solve(int idx,int[] a,int t,List<List<Integer>> ans,List<Integer>l)
    {
        if(t==0)
        {
            ans.add(new ArrayList<>(l));
            return;
        }
        for(int i=idx;i<a.length;i++)
        {
            if(i>idx&&a[i]==a[i-1])
            {
                continue;
            }
            if(a[i]>t)
            {
                break;
            }
            l.add(a[i]);
            solve(i+1,a,t-a[i],ans,l);
            l.remove(l.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(candidates);
        solve(0,candidates,target,ans,new ArrayList<>());
        return ans;
    }
}