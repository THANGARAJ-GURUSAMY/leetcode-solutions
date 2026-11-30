class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int[] p=new int[arr.length+1];
        int n=arr.length;
        for(int i=0;i<n;i++)
        {
            p[i+1]=p[i]+arr[i];
        }
        int sum=0;
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j+=2)
            {
                sum+=p[j+1]-p[i];
            }
        }
        return sum;
    }
}