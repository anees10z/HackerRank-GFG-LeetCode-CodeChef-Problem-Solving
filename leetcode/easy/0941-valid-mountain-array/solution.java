class Solution {
    public boolean validMountainArray(int[] arr) {
        int len = arr.length;
        if (len < 3)
            return false;
        boolean up = false;
        boolean down = false;

        for (int i = 0; i < len - 1; i++) {
            if (arr[i] == arr[i + 1])
                return false;
            else if (arr[i] < arr[i + 1]) {
                if (down)
                    return false;
                up = true;
            } else if (arr[i] > arr[i + 1]) {
                if (!up)
                    return false;
                down = true;
            }
        }

        return up && down;
    }
}