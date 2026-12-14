class Solution {
    public int sumOfGoodIntegers(int n, int k) {
        int min=Math.max(1,n-k);
        int max=n+k;
        int res=0;
        for(int i=min;i<=max;i++)
        {
            if(Math.abs(n-i)<=k&&(n&i)==0)
            {
                res+=i;
            }
        }
        return res;
    }
}