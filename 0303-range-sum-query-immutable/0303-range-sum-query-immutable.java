class NumArray {
    int[] prefix;

    public NumArray(int[] nums) {
        prefix=new int[nums.length];
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
            prefix[i]=sum;
        }
    }
    
    public int sumRange(int left, int right) {
        int sum=prefix[right];
        if(left!=0)
        {
            sum-=prefix[left-1];

        }
        return sum;
    }
}

