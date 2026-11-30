class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int[] p=new int[words.length+1];
        for(int i=0;i<words.length;i++)
        {
            String m=words[i];
            char f=m.charAt(0);
            char l=m.charAt(m.length()-1);
            if("aeiou".indexOf(f)!=-1&&"aeiou".indexOf(l)!=-1)
            {
                p[i+1]=p[i]+1;
            }
            else
            {
                p[i+1]=p[i];
            }

        }
        int[] ans=new int[queries.length];
        for(int i=0;i<queries.length;i++)
        {
            int left=queries[i][0];
            int right=queries[i][1];
            ans[i]=p[right+1]-p[left];
        }
        return ans;
    }
}