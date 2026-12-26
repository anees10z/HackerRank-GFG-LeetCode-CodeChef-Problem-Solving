class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();
        boolean[] isON = new boolean[101];

        int len = bulbs.size();

        for (int i = 0; i < len; i++) {
            int currBulb = bulbs.get(i);
            if (isON[currBulb])
                isON[currBulb] = false;
            else
                isON[currBulb] = true;
        }

        for (int i = 1; i < 101; i++) {
            if (isON[i])
                res.add(i);
        }

        return res;
    }
}

// BruteForce - using Map
// class Solution {
//     public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
//         Map<Integer, Integer> map = new HashMap<>();
//         List<Integer> res = new ArrayList<>();
//         boolean[] isON = new boolean[101];

//         int len = bulbs.size();

//         for (int i = 0; i < len; i++) {
//             int currBulb = bulbs.get(i);
//             if (map.containsKey(currBulb)) {
//                 map.put(currBulb, map.getOrDefault(currBulb, 0) + 1);
//                 if ((map.get(currBulb) & 1) != 0) {
//                     isON[currBulb] = true;
//                 } else {
//                     isON[currBulb] = false;
//                 }
//             } else {
//                 map.put(currBulb, 1);
//                 isON[currBulb] = true;
//             }
//         }

//         for (int i = 1; i < 101; i++) {
//             if (isON[i])
//                 res.add(i);
//         }

//         return res;
//     }
// }