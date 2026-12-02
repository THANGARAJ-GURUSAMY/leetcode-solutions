class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        Map<Integer, Integer> m=new HashMap<>();
        int sum=0;
        int res=0;
        int i=0;
        for(int j=0;j<nums.length;j++)
        {
            while(m.containsKey(nums[j]))
            {
                res=Math.max(res,sum);
                sum-=nums[i];
                m.put(nums[i],m.get(nums[i])-1);
                if(m.get(nums[i])==0)
                {
                    m.remove(nums[i]);
                }
                i++;
            }
            sum+=nums[j];
            m.put(nums[j],m.getOrDefault(nums[j],0)+1);
        }
        res=Math.max(res,sum);
        return res;
    }
}