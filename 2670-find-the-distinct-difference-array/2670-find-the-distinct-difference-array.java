class Solution {
    public int[] distinctDifferenceArray(int[] nums) {
        int[] p=new int[nums.length];
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            set.add(nums[i]);
            p[i]=set.size();
        }
        set.clear();
        int[] s=new int[nums.length];
        for(int i=nums.length-1;i>=0;i--)
        {
            s[i]=set.size();
            set.add(nums[i]);
        }
        int[] res=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            res[i]=p[i]-s[i];
        }
        return res;
    }
}