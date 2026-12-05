class Solution {
    public String resultingString(String s) {
        int n = s.length();
        int i = 0;
        Stack<Character> st = new Stack<>();
        while (i < n) { 
            if(!st.isEmpty()&& ((st.peek() == 'z' && s.charAt(i) == 'a') ||
                        (st.peek() == 'a' && s.charAt(i) == 'z') ||
                        st.peek() == s.charAt(i) + 1 ||
                        st.peek() == s.charAt(i) - 1)) {

                    st.pop();
                } else
                st.push(s.charAt(i));
            i++;
            }
        StringBuilder result = new StringBuilder();

        while (!st.isEmpty()) {
            result.append(st.pop());
        }
        return result.reverse().toString();
    }
}