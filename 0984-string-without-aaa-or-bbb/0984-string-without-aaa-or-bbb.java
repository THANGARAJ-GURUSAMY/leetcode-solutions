class Solution {
    public String strWithout3a3b(int a, int b) {
        PriorityQueue<int[]> q=new PriorityQueue<>((y,x)->Integer.compare(x[1],y[1]));
        if(a>0)
        {
            q.add(new int[]{'a',a});
        }
        if(b>0)
        {
            q.add(new int[]{'b',b});
        }
        StringBuilder sb=new StringBuilder();
        while(!q.isEmpty())
        {
            int[] curr=q.poll();
            int n=sb.length();
            if(n>=2&&sb.charAt(n-1)==curr[0]&&sb.charAt(n-2)==curr[0])
            {
                if(q.isEmpty())
                {
                    break;
                }
                int[] s=q.poll();
                sb.append((char)s[0]);
                s[1]--;
                if(s[1]>0)
                {
                    q.add(s);
                }
                q.add(curr);
            }
            else
            {
                sb.append((char)curr[0]);
                curr[1]--;
                if(curr[1]>0)
                {
                    q.add(curr);
                }
            }
        }
        return sb.toString();
    }
}