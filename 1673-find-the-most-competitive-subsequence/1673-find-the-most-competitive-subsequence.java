class Solution {
    public int[] mostCompetitive(int[] nums, int k) {
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<nums.length;i++)
        {
            while(!s.isEmpty()&&s.peek()>nums[i]&&s.size()+nums.length-i>k)
            {
                s.pop();
            }
            if(s.size()<k)
            {
                s.push(nums[i]);
            }
        }
        int[] ans=new int[k];
        for(int i=0;i<k;i++)
        {
            ans[i]=s.get(i);
        }
        return ans;
    }
}