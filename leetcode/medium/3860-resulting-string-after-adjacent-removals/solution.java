class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        int len = s.length();
        int top = -1;
        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);
            if (top == -1) {
                sb.append(ch);
                top++;
            } else {
                int diff = Math.abs(ch - sb.charAt(top));
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(top);
                    top--;
                } else {
                    sb.append(ch);
                    top++;
                }
            }
        }

        return sb.toString();
    }
}
// Brute Force - (TLE)
// class Solution {
//     public String resultingString(String s) {
//         StringBuilder sb = new StringBuilder(s);
//         int i = 0;
//         while (sb.length() > 1 && i < sb.length() - 1) {
//             char ch1 = sb.charAt(i);
//             char ch2 = sb.charAt(i + 1);
//             int diff = Math.abs(ch1 - ch2);
//             if (diff == 1 || diff == 25) {
//                 sb.delete(i, i + 2);
//                 i = 0;
//             } else {
//                 i++;
//             }
//         }
//         return sb.toString();
//     }
// }