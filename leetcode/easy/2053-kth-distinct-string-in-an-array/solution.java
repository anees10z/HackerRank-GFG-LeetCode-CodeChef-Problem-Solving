class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> counts = new HashMap<>();

        for (String s : arr) {
            counts.put(s, counts.getOrDefault(s, 0) + 1);
        }

        for (String s : arr) {
            if (counts.get(s) == 1 && --k == 0) {
                return s;
            }
        }

        return "";
    }
}

// class Solution {
//     public String kthDistinct(String[] arr, int k) {
//         Map<String, Integer> map = new HashMap<>();
//         int len = arr.length;

//         for (int i = 0; i < len; i++) {
//             map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
//         }

//         for (int i = 0; i < len; i++) {
//             if (k > 0 && map.get(arr[i]) == 1) {
//                 k--;
//             }
//             if (k == 0)
//                 return arr[i];
//         }
//         return "";
//     }
// }
