# Largest Integer With Given Digit Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given two non-negative integers `n` and `s`.

Return the  **largest**  integer that has  **at most**  `n` digits and whose sum of digits is `s`. If no such integer exists, return -1.

 

Original
Java
 **Example 1:** 

 **Input:**  n = 2, s = 9

 **Output:**  90

 **Explanation:** 

The largest integer with at most 2 digits that has a sum of digits of 9 is 90.

 **Example 2:** 

 **Input:**  n = 2, s = 19

 **Output:**  -1

 **Explanation:** 

There is no integer with at most 2 digits that has a sum of digits of 19, so the answer is -1.

 **Example 3:** 

 **Input:**  n = 5, s = 0

 **Output:**  0

 **Explanation:** 

The only non-negative integer whose digits sum to 0 is 0.

 

 **Constraints:** 

- 1 <= n <= 5
- 0 <= s <= 100

## Solution

**Language:** Java  
**Runtime:** 78 ms (beats 17.42%)  
**Memory:** 42.2 MB (beats 34.63%)  
**Submitted:** 2026-11-30T04:03:27.522Z  

```java
class Solution {
    public static int sumDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    public int largestInteger(int n, int s) {
        if (s > 9 * n)
            return -1;
        if (s == 0)
            return 0;

        int max = Integer.MIN_VALUE;
        int pow = -1;
        int r = 0;
        for (int i = 0; i < n; i++) {
            pow++;
            r++;
        }
        int range = (int) Math.pow(10, r);
        for (int i = (int) Math.pow(10, pow); i < range; i++) {
            int sum = sumDigits(i);
            if (sum == s) {
                max = i;
            }
        }
        return max;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/largest-integer-with-given-digit-sum/)