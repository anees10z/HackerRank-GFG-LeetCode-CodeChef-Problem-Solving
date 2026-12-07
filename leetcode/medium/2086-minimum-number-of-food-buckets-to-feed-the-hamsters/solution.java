class Solution {
    public int minimumBuckets(String hamsters) {
        StringBuilder sb = new StringBuilder(hamsters);
        int len = sb.length();
        int count = 0;

        for (int i = 0; i < len; i++) {
            char curr = sb.charAt(i);
            if (curr == '.')
                continue;
            if (curr == 'f')
                continue;

            if (i > 0 && sb.charAt(i - 1) == 'f') {
                continue;
            }

            if (i + 1 < len && sb.charAt(i + 1) == '.') {
                sb.setCharAt(i + 1, 'f');
                count++;
            } else if (i > 0 && sb.charAt(i - 1) == '.') {
                sb.setCharAt(i - 1, 'f');
                count++;
            } else {
                return -1;
            }
        }
        return count;
    }
}