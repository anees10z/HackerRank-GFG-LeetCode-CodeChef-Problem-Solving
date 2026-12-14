// optimized
// sb also used as stack here
class Solution {
    public String removeDuplicates(String s) {

        StringBuilder st = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char curr = s.charAt(i);

            int len = st.length();

            if (len > 0 && st.charAt(len - 1) == curr) {
                st.deleteCharAt(len - 1);
            } else {
                st.append(curr);
            }
        }

        return st.toString();
    }
}

// class Solution {
//     public String removeDuplicates(String s) {
//         Stack<Character> st = new Stack<>();
//         StringBuilder res = new StringBuilder();
//         int len = s.length();
//         for (int i = 0; i < len; i++) {
//             char curr = s.charAt(i);
//             if (!st.isEmpty() && st.peek() == curr) {
//                 st.pop();
//             } else {
//                 st.push(curr);
//             }
//         }
//         while (!st.isEmpty()) {
//             res.insert(0, st.peek());
//             st.pop();
//         }
//         return res.toString();
//     }
// }
