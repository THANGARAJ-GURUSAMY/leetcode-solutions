class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> m=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            m.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++)
        {
            int old=operations[i][0];
            int ne=operations[i][1];
            int idx=m.get(old);
            m.remove(old);
            m.put(ne,idx);
            nums[idx]=ne;
        }
        return nums;
    }
}