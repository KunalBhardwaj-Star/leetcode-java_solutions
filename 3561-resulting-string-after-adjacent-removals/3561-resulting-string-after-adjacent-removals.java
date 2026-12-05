class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        char ch[] = s.toCharArray();

        for(char curr : ch){
            if(!st.isEmpty()){
                char top = st.peek();
                int diff = Math.abs(top - curr);

                if(diff == 1 || diff == 25){
                    st.pop();
                    continue;
                }
            }

            st.push(curr);
        }

        StringBuilder sb = new StringBuilder();

        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}