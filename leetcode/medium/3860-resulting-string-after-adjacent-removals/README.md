# Resulting String After Adjacent Removals

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a string `s` consisting of lowercase English letters.

You  **must**  repeatedly perform the following operation while the string `s` has  **at least**  two  **consecutive** characters:

- Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in either order (e.g., 'a' and 'b', or 'b' and 'a').
- Shift the remaining characters to the left to fill the gap.

Return the resulting string after no more operations can be performed.

 **Note:**  Consider the alphabet as circular, thus `'a'` and `'z'` are consecutive.

 

 **Example 1:** 

 **Input:**  s = "abc"

 **Output:**  "c"

 **Explanation:** 

- Remove "ab" from the string, leaving "c" as the remaining string.
- No further operations are possible. Thus, the resulting string after all possible removals is "c".

 **Example 2:** 

 **Input:**  s = "adcb"

 **Output:**  ""

 **Explanation:** 

- Remove "dc" from the string, leaving "ab" as the remaining string.
- Remove "ab" from the string, leaving "" as the remaining string.
- No further operations are possible. Thus, the resulting string after all possible removals is "".

 **Example 3:** 

 **Input:**  s = "zadb"

 **Output:**  "db"

 **Explanation:** 

- Remove "za" from the string, leaving "db" as the remaining string.
- No further operations are possible. Thus, the resulting string after all possible removals is "db".

 

 **Constraints:** 

- 1 <= s.length <= 105
- s consists only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 82 ms (beats 81.65%)  
**Memory:** 47.5 MB (beats 76.15%)  
**Submitted:** 2026-12-05T07:42:35.782Z  

```java
class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        int len = s.length();
        int top = -1;
        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);
            if (top == -1) {
                sb.append(ch);
                top++;
            } else {
                int diff = Math.abs(ch - sb.charAt(top));
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(top);
                    top--;
                } else {
                    sb.append(ch);
                    top++;
                }
            }
        }

        return sb.toString();
    }
}
// Brute Force - (TLE)
// class Solution {
//     public String resultingString(String s) {
//         StringBuilder sb = new StringBuilder(s);
//         int i = 0;
//         while (sb.length() > 1 && i < sb.length() - 1) {
//             char ch1 = sb.charAt(i);
//             char ch2 = sb.charAt(i + 1);
//             int diff = Math.abs(ch1 - ch2);
//             if (diff == 1 || diff == 25) {
//                 sb.delete(i, i + 2);
//                 i = 0;
//             } else {
//                 i++;
//             }
//         }
//         return sb.toString();
//     }
// }
```

---

[View on LeetCode](https://leetcode.com/problems/resulting-string-after-adjacent-removals/)