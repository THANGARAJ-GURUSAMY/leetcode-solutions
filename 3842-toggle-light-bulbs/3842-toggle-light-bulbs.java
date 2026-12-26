class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set=new TreeSet<>();
        for(int t:bulbs)
        {
            if(set.contains(t))
            {
                set.remove(t);
            }
            else
            {
                set.add(t);
            }
        }
        List<Integer> l=new ArrayList<>(set);
        return l;
    }
}