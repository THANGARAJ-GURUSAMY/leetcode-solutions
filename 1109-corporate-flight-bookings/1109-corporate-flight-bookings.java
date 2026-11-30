class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] p=new int[n];
        for(int i=0;i<bookings.length;i++)
        {
            int s=bookings[i][0];
            int e=bookings[i][1];
            int seat=bookings[i][2];
            for(int j=s-1;j<e;j++)
            {
                p[j]+=seat;
            }
        }
        return p;
    }
}