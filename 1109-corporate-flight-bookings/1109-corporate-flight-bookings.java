class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] p=new int[n];
        for(int i=0;i<bookings.length;i++)
        {
            int s=bookings[i][0];
            int e=bookings[i][1];
            int seat=bookings[i][2];
            p[s-1]+=seat;
            if(e<n)
            {
                p[e]-=seat;
            }
        }
        for(int i=1;i<p.length;i++)
        {
            p[i]+=p[i-1];
        }
        return p;
    }
}