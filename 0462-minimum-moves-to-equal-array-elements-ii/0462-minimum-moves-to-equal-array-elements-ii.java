class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int mid=nums[nums.length/2];
        int c=0;
        for(int t:nums)
        {
            c+=Math.abs(t-mid);
        }
        return c;
    }
}