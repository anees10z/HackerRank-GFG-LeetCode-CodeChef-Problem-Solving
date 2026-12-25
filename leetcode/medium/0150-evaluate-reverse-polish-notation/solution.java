class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> st = new ArrayDeque<>();
        int len = tokens.length;

        int ans = 0;
        for (int i = 0; i < len; i++) {
            String curr = tokens[i];
            int num1 = 0;
            int num2 = 0;
            switch (curr) {
                case "+":
                    num1 = st.pop();
                    num2 = st.pop();
                    ans = num1 + num2;
                    st.push(ans);
                    break;
                case "-":
                    num1 = st.pop();
                    num2 = st.pop();
                    ans = num2 - num1;
                    st.push(ans);
                    break;
                case "*":
                    num1 = st.pop();
                    num2 = st.pop();
                    ans = num1 * num2;
                    st.push(ans);
                    break;
                case "/":
                    num1 = st.pop();
                    num2 = st.pop();
                    ans = num2 / num1;
                    st.push(ans);
                    break;
                default:
                    st.push(Integer.parseInt(curr));
            }
        }
        return st.peek();
    }
}