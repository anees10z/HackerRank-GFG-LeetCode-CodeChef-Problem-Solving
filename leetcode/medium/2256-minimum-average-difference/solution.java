class Solution {
    public int minimumAverageDifference(int[] nums) {
        int len = nums.length;
        long[] prefix = new long[len];
        long min = Integer.MAX_VALUE;
        int idx = 0;
        // prefix sum
        prefix[0] = nums[0];
        for (int i = 1; i < len; i++) {
            prefix[i] = nums[i] + prefix[i - 1];
        }

        for (int i = 0; i < len; i++) {
            long a = prefix[i] / (i + 1);
            long b = (i == len - 1) ? 0 : (prefix[len - 1] - prefix[i]) / (len - i - 1);
            long diff = Math.abs(a - b);
            if (diff < min) {
                min = diff;
                idx = i;
            }
        }
        return idx;
    }
}