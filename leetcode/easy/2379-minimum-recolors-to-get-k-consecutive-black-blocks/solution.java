class Solution {
    public int minimumRecolors(String blocks, int k) {
        int len = blocks.length();
        int whiteCount = 0;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < k; i++) {
            if (blocks.charAt(i) == 'W') {
                whiteCount++;
            }
        }
        min = Math.min(whiteCount, min);
        for (int i = k; i < len; i++) {
            char remove = blocks.charAt(i - k);
            char curr = blocks.charAt(i);
            if (curr == 'W')
                whiteCount++;
            if (remove == 'W')
                whiteCount--;
            min = Math.min(whiteCount, min);
        }
        return min;
    }
}