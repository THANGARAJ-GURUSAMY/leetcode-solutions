class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> l=new ArrayList<>();
        int s=newInterval[0];
        int e=newInterval[1];
        for(int i=0;i<intervals.length;i++)
        {
            if(intervals[i][1]<s)
            {
                l.add(intervals[i]);
            }
            else if(intervals[i][0]<=e)
            {
                s=Math.min(intervals[i][0],s);
                e=Math.max(intervals[i][1],e);
            }
            else
            {
                l.add(new int[]{s,e});
                s=intervals[i][0];
                e=intervals[i][1];
            }
        }
        l.add(new int[]{s,e});
        return l.toArray(new int[l.size()][]);
    }
}