class Solution {
    public int secondHighest(String s) {
        boolean[] nums = new boolean[10];
        int count = 2;

        for (char ch : s.toCharArray()) {
            if (ch >= '0' && ch <= '9') {
                nums[ch - '0'] = true;
            }
        }

        for (int i = 9; i >= 0; i--) {
            if (nums[i] && --count == 0) {
                return i;
            }
        }

        return -1;
    }
}