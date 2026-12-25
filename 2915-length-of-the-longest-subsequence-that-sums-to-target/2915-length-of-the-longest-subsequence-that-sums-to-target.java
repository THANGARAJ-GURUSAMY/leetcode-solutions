class Solution {
    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        int[][] dp=new int[nums.size()][target+1];
        for(int i=0;i<nums.size();i++)
        {
            Arrays.fill(dp[i],-1);
        }
        int ans=rec(nums.size()-1,nums,target,dp);
        return ans<0?-1:ans;
    }
    public static int rec(int i,List<Integer> l,int sum,int[][] dp)
    {
        if(i==0)
        {
            if(sum==0)
            {
                return 0;
            }
            if(l.get(0)==sum)
            {
                return 1;
            }
            return -100000;
        }
        if(dp[i][sum]!=-1)
        {
            return dp[i][sum];
        }
        int p=-100000;
        if(l.get(i)<=sum)
        {
            int ans=rec(i-1,l,sum-l.get(i),dp);
            if(ans!=-100000)
            {
                p=1+ans;
            }
        }
        int np=rec(i-1,l,sum,dp);
        return dp[i][sum]=Math.max(p,np);
    }
}