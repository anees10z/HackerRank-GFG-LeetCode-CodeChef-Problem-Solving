class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        int len = arr.length;

        for (int i = 0; i < len; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for (int i = 0; i < len; i++) {
            if (k > 0 && map.get(arr[i]) == 1) {
                k--;
            }
            if (k == 0)
                return arr[i];
        }
        return "";
    }
}
