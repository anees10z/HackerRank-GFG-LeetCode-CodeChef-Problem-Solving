class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int wordLen = words.length;
        int len = 0;
        int sLen = s.length();
        if (s.charAt(0) != words[0].charAt(0))
            return false;

        for (int i = 0; i < wordLen; i++) {
            if (len < sLen) {
                if (s.contains(words[i])) {
                    len += words[i].length();
                } else {
                    return false;
                }
            } else {
                break;
            }
        }
        return (len == sLen) ? true : false;
    }
}