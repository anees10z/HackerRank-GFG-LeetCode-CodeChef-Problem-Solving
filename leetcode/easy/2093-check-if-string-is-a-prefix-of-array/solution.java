class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int len = 0;

        for (String word : words) {
            if (!s.startsWith(word, len)) {
                return false;
            }

            len += word.length();

            if (len == s.length()) {
                return true;
            }
        }

        return false;
    }
}

// class Solution {
//     public boolean isPrefixString(String s, String[] words) {
//         int wordLen = words.length;
//         int len = 0;
//         int sLen = s.length();
//         if (s.charAt(0) != words[0].charAt(0))
//             return false;

//         for (int i = 0; i < wordLen; i++) {
//             if (len < sLen) {
//                 if (s.contains(words[i])) {
//                     len += words[i].length();
//                 } else {
//                     return false;
//                 }
//             } else {
//                 break;
//             }
//         }
//         return (len == sLen) ? true : false;
//     }
// }