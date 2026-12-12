class Solution {
    private void solve(int[] nums,List<List<Integer>> ans,List<Integer> l,boolean[] freq)
    {
        if(l.size()==nums.length)
        {
            ans.add(new ArrayList<>(l));
            return;
        }
        for(int i=0;i<nums.length;i++)
        {
            if(!freq[i])
            {
                freq[i]=true;
                l.add(nums[i]);
                solve(nums,ans,l,freq);
                l.remove(l.size()-1);
                freq[i]=false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> l=new ArrayList<>();
        boolean[] freq=new boolean[nums.length];
        solve(nums,ans,l,freq);
        return ans;
    }
}