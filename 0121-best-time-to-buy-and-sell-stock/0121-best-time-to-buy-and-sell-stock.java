class Solution {
    public int maxProfit(int[] prices) {
        int min=Integer.MAX_VALUE;
        int maxP=0;
        for(int t:prices)
        {
            if(t<min)
            {
                min=t;
            }
            else
            {
                int p=t-min;
                maxP=Math.max(maxP,p);
            }
        }
        return maxP;
    }
}