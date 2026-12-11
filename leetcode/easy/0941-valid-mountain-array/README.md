# Valid Mountain Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of integers `arr`, return  *`true` if and only if it is a valid mountain array*.

Recall that arr is a mountain array if and only if:

- arr.length >= 3
- There exists some i with 0 < i < arr.length - 1 such that: arr[0] < arr[1] <... < arr[i - 1] < arr[i] arr[i] > arr[i + 1] >... > arr[arr.length - 1]

 

Original
Java
 **Example 1:** 

```
Input: arr = [2,1]
Output: false

```

 **Example 2:** 

```
Input: arr = [3,5,5]
Output: false

```

 **Example 3:** 

```
Input: arr = [0,3,2,1]
Output: true

```

 

 **Constraints:** 

- 1 <= arr.length <= 104
- 0 <= arr[i] <= 104

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 14.33%)  
**Memory:** 46.7 MB (beats 83.64%)  
**Submitted:** 2026-12-11T04:21:33.193Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/valid-mountain-array/)