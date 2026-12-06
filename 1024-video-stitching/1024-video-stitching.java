class Solution {
    public int videoStitching(int[][] clips, int time) {
        Arrays.sort(clips,(a,b)->Integer.compare(a[0],b[0]));
        int c=0;
        int l=0;
        int r=0;
        while(r<time)
        {
            int far=r;
            while(l<clips.length&&clips[l][0]<=r)
            {
                far=Math.max(far,clips[l][1]);
                l++;
            }
            if(far==r)
            {
                return -1;
            }
            c++;
            r=far;
        }
        return c;
    }
}