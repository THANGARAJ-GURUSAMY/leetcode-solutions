class Solution {
    public int minMoves(int[] nums) {
        int min=Integer.MAX_VALUE;
        for(int t:nums)
        {
            min=Math.min(min,t);
        }
        int sum=0;
        for(int t:nums)
        {
            sum+=t-min;
        }
        return sum;
    }
}