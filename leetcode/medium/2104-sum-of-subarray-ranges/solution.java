class Solution {
    public long subArrayRanges(int[] nums) {
        int len = nums.length;
        long sum = 0;

        for (int i = 0; i < len; i++) {
            long min = nums[i];
            long max = nums[i];
            for (int j = i + 1; j < len; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                sum += max - min;
            }
        }
        return sum;
    }
}