class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] p=new int[1001];
        for(int i=0;i<trips.length;i++)
        {
            int pa=trips[i][0];
            int from=trips[i][1];
            int to=trips[i][2];
            p[from]+=pa;
            p[to]-=pa;
        }
        int sum=0;
        for(int i=0;i<p.length;i++)
        {
            sum+=p[i];
            if(sum>capacity)
            {
                return false;
            }
        }
        return true;
    }
}