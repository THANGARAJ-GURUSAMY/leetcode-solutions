class Solution {
    public int minDominoRotations(int[] tops, int[] bottoms) {
        int n=tops.length;
        int ans=Math.min(check(tops[0],tops,bottoms,n),check(bottoms[0],tops,bottoms,n));
        return ans==Integer.MAX_VALUE? -1:ans;
    }
    public int check(int target,int[] top,int[] bottom,int n)
    {
        int rtop=0;
        int rbottom=0;
        for(int i=0;i<n;i++)
        {
        if(top[i]!=target&&bottom[i]!=target)
        {
            return Integer.MAX_VALUE;
        }
        if(top[i]!=target)
        {
            rtop++;
        }
        if(bottom[i]!=target)
        {
            rbottom++;
        }
        }
        return Math.min(rtop,rbottom);
    }
}