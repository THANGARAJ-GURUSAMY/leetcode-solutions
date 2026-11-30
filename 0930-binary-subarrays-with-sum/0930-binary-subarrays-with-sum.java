class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int sum=0;
        int c=0;
        Map<Integer,Integer> m=new HashMap<>();
        m.put(0,1);
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
            if(m.containsKey(sum-goal))
            {
                c+=m.get(sum-goal);
            }
            m.put(sum,m.getOrDefault(sum,0)+1);
        }
        return c;
    }
}