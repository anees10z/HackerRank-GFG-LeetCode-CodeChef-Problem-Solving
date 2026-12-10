class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        int len = nums.length;
        int len2 = operations.length;
        for (int i = 0; i < len; i++) {
            map.put(nums[i], i);
        }
        for (int i = 0; i < len2; i++) {
            int num = operations[i][0];
            int replace = operations[i][1];
            if (map.containsKey(num)) {
                int idx = map.get(num);
                nums[idx] = replace;
                map.put(replace, idx);
            }
        }
        return nums;
    }
}