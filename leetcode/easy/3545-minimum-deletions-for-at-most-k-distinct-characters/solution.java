class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int len = s.length();
        int minDel = 0;

        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        for (int i = 0; i < 26 - k; i++) {
            minDel += freq[i];
        }

        return minDel;
    }
}