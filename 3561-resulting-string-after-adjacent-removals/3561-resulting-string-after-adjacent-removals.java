import java.util.*;

class Solution {
    public String resultingString(String s) {

        Stack<Character> st = new Stack<>();

        for(int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if(!st.isEmpty()) {

                char ch = st.peek();

                if(Math.abs(ch - c) == 1 || Math.abs(ch - c) == 25) {
                    st.pop();
                }
                else {
                    st.push(c);
                }

            }
            else {
                st.push(c);
            }
        }

        StringBuilder sb = new StringBuilder();

        while(!st.isEmpty()) {
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}