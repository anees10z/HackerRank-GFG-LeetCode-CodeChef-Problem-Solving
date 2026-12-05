# Matrix Diagonal Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a square matrix `mat`, return the sum of the matrix diagonals.

Only include the sum of all the elements on the primary diagonal and all the elements on the secondary diagonal that are not part of the primary diagonal.

 

 **Example 1:** 

```
Input: mat = [[1,2,3],
              [4,5,6],
              [7,8,9]]
Output: 25
Explanation: Diagonals sum: 1 + 5 + 9 + 3 + 7 = 25
Notice that element mat[1][1] = 5 is counted only once.

```

 **Example 2:** 

```
Input: mat = [[1,1,1,1],
              [1,1,1,1],
              [1,1,1,1],
              [1,1,1,1]]
Output: 8

```

 **Example 3:** 

```
Input: mat = [[5]]
Output: 5

```

 

 **Constraints:** 

- n == mat.length == mat[i].length
- 1 <= n <= 100
- 1 <= mat[i][j] <= 100

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 45.7 MB (beats 87.78%)  
**Submitted:** 2026-12-05T07:45:20.032Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/matrix-diagonal-sum/)