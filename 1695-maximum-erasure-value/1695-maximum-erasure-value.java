class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        Set<Integer> st=new HashSet<>();
        int sum=Integer.MIN_VALUE;
        int ans=0;
        int left=0;
        for(int i=0;i<nums.length;i++)
        {
            while(st.contains(nums[i]))
            {
                ans-=nums[left];
                st.remove(nums[left]);
                left++;
            }
            ans+=nums[i];
            st.add(nums[i]);
            sum=Math.max(sum,ans);
        }
        return sum;
    }
}