# Second Largest Digit in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an alphanumeric string `s`, return *the **second largest** numerical digit that appears in* `s` *, or* `-1` *if it does not exist*.

An **alphanumeric** string is a string consisting of lowercase English letters and digits.

 

Original
Java
 **Example 1:** 

```
Input: s = "dfa12321afd"
Output: 2
Explanation: The digits that appear in s are [1, 2, 3]. The second largest digit is 2.

```

 **Example 2:** 

```
Input: s = "abc1111"
Output: -1
Explanation: The digits that appear in s are [1]. There is no second largest digit. 

```

 

 **Constraints:** 

- `1 <= s.length <= 500`
- `s` consists of only lowercase English letters and digits.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 42.7 MB (beats 84.57%)  
**Submitted:** 2027-01-02T05:37:09.151Z  

```java
class Solution {
    public int secondHighest(String s) {
        boolean[] nums = new boolean[10];
        int count = 2;

        for (char ch : s.toCharArray()) {
            if (ch >= '0' && ch <= '9') {
                nums[ch - '0'] = true;
            }
        }

        for (int i = 9; i >= 0; i--) {
            if (nums[i] && --count == 0) {
                return i;
            }
        }

        return -1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/second-largest-digit-in-a-string/)