class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> s=new Stack<>();
        for(char c:num.toCharArray())
        {
            while(!s.isEmpty()&&k>0&&s.peek()>c)
            {
                s.pop();
                k--;
            }
            s.push(c);
        }
        while(k>0&&!s.isEmpty())
        {
            s.pop();
            k--;
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.size();i++)
        {
            sb.append(s.get(i));
        }
        while(sb.length()>1&&sb.charAt(0)=='0')
        {
            sb.deleteCharAt(0);
        }
        if(sb.length()==0)
        {
            return "0";
        }
        return sb.toString();
    }
}