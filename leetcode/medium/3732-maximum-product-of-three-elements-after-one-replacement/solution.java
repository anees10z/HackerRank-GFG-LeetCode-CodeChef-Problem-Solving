class Solution {
    public long maxProduct(int[] nums) {
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            nums[i] = (nums[i] < 0) ? nums[i] * (-1) : nums[i];
        }
        long first = Integer.MIN_VALUE;
        long second = Integer.MIN_VALUE;
        for (int i = 0; i < len; i++) {
            if (nums[i] > first) {
                second = first;
                first = nums[i];
            } else if (nums[i] > second) {
                second = nums[i];
            }
        }
        return first * second * 100000;
    }
}