class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer, Integer> map = new HashMap<>();
        int len = edges.length;

        for (int i = 0; i < len; i++) {
            map.put(edges[i][0], map.getOrDefault(edges[i][0], 0) + 1);
            map.put(edges[i][1], map.getOrDefault(edges[i][1], 0) + 1);

            if (map.get(edges[i][0]) > 1)
                return edges[i][0];
            if (map.get(edges[i][1]) > 1)
                return edges[i][1];
        }

        return -1;
    }
}