class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] a=new int[26];
        for(char c:tasks)
        {
            a[c-'A']++;
        }
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int t:a)
        {
            if(t>0)
            {
                pq.add(t);
            }
        }
        int time=0;
        while(!pq.isEmpty())
        {
            List<Integer>  l=new ArrayList<>();
            for(int i=0;i<=n;i++)
            {
                if(!pq.isEmpty())
                {
                int c=pq.poll();
                c--;
                if(c>0)
                {
                    l.add(c);
                }
                }
                time++;
                if(pq.isEmpty()&&l.isEmpty())
                {
                    break;
                }
            }
            for(int i=0;i<l.size();i++)
            {
                pq.add(l.get(i));
            }
        }
        return time;

    }
}