class Solution {
    public int twoCitySchedCost(int[][] costs) {
        Arrays.sort(costs,(a,b)->Long.compare((long)a[0]-a[1],(long)b[0]-b[1]));
        int n=costs.length/2;
        long sum=0;
        for(int i=0;i<costs.length;i++)
        {
            if(i<n)
            {
                sum+=costs[i][0];
            }
            else
            {
                sum+=costs[i][1];
            }
        }
        return (int)sum;
    }
}