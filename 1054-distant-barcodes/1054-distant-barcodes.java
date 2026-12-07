class Solution {
    public int[] rearrangeBarcodes(int[] barcodes) {
        Map<Integer,Integer> m=new HashMap<>();
        for(int t:barcodes)
        {
            m.put(t,m.getOrDefault(t,0)+1);
        }
        PriorityQueue<int[]> q=new PriorityQueue<>((a,b)->Integer.compare(b[1],a[1]));
        for(int key:m.keySet())
        {
            q.add(new int[]{key,m.get(key)});
        }
        int[] ans=new int[barcodes.length];
        int index=0;
        int[] prev=null;
        while(!q.isEmpty())
        {
            int[] curr=q.poll();
            ans[index++]=curr[0];
            curr[1]--;
            if(prev!=null&&prev[1]>0)
            {
                q.add(prev);
            }
            prev=curr;
        }
        return ans;
    }
}