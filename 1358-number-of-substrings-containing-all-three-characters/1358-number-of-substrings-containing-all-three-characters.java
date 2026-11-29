class Solution {
    public int numberOfSubstrings(String s) {
        int i=0;
        int c=0;
        int ans=0;
        int[] a=new int[3];
        for(int j=0;j<s.length();j++)
        {
            a[s.charAt(j)-'a']++;
            while(a[0]>0&&a[1]>0&&a[2]>0)
            {
                c=s.length()-j;
                ans+=c;
                a[s.charAt(i)-'a']--;
                i++;
            }

        }
        return ans;
    }
}