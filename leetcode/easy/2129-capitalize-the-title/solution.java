class Solution {
    public String capitalizeTitle(String title) {
        StringBuilder sb = new StringBuilder(title);
        int len = sb.length();
        int l = 0;

        for (int i = 0; i < len; i++) {
            char curr = sb.charAt(i);
            if (curr == ' ') {
                for (int k = i - 1; k >= l; k--)
                    sb.setCharAt(k, Character.toLowerCase(sb.charAt(k)));
                if (i - l > 2)
                    sb.setCharAt(l, Character.toUpperCase(sb.charAt(l)));
                l = i + 1;
            }
        }
        for (int k = len - 1; k >= l; k--)
            sb.setCharAt(k, Character.toLowerCase(sb.charAt(k)));
        if (len - l > 2)
            sb.setCharAt(l, Character.toUpperCase(sb.charAt(l)));

        return sb.toString();
    }
}