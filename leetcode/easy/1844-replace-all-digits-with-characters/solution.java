class Solution {
    public String replaceDigits(String s) {
        StringBuilder res = new StringBuilder(s);
        int len = res.length();

        for (int i = 1; i < len; i += 2) {
            int curr = res.charAt(i) - '0';
            int shift = res.charAt(i - 1);
            res.setCharAt(i, (char) (curr + shift));
        }

        return res.toString();
    }
}