class Solution {
    public int distributeCandies(int[] candyType) {
        int n=candyType.length;
        Set<Integer> set=new HashSet<>();
        for(int t:candyType)
        {
            set.add(t);
        }
        return Math.min(set.size(),n/2);
    }
}