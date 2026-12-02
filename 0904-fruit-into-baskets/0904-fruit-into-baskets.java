class Solution {
    public int totalFruit(int[] fruits) {
       int i=0;
       int max=0;
       Map<Integer, Integer> m=new HashMap<>();
       for(int j=0;j<fruits.length;j++)
       {
          m.put(fruits[j],m.getOrDefault(fruits[j],0)+1);
          while(m.size()>2)
          {
            m.put(fruits[i],m.get(fruits[i])-1);
            if(m.get(fruits[i])==0)
            {
                m.remove(fruits[i]);
            }
            i++;
          }
          max=Math.max(max,j-i+1);
       }
       return max;
    }
}