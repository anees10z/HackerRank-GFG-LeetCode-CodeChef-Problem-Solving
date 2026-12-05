class Solution {
    public static int left(int[][] mat, int i, int j) {
        int len = mat.length;
        int sum = 0;
        while (i < len) {
            sum += mat[i++][j++];
        }
        return sum;
    }

    public static int right(int[][] mat, int i, int j) {
        int len = mat.length;
        int sum = 0;
        while (i < len) {
            sum += mat[i++][j--];
        }
        return sum;
    }

    public int diagonalSum(int[][] mat) {
        int sum = 0;
        int len = mat.length;
        sum += left(mat, 0, 0);
        sum += right(mat, 0, len - 1);
        if (len % 2 == 0)
            return sum;
        return sum - mat[len / 2][len / 2];
    }
}

// class Solution {
//     public int diagonalSum(int[][] mat) {
//         int n = mat.length;
//         int sum = 0;

//         for (int i = 0; i < n; i++) {
//             // Primary diagonal
//             sum += mat[i][i];

//             // Secondary diagonal, unless it's the same center element
//             if (i != n - 1 - i) {
//                 sum += mat[i][n - 1 - i];
//             }
//         }

//         return sum;
//     }
// }