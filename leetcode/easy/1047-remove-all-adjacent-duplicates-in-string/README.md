# Remove All Adjacent Duplicates In String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a string `s` consisting of lowercase English letters. A  **duplicate removal**  consists of choosing two  **adjacent**  and  **equal**  letters and removing them.

We repeatedly make  **duplicate removals**  on `s` until we no longer can.

Return  *the final string after all such duplicate removals have been made*. It can be proven that the answer is  **unique**.

 

Original
Java
 **Example 1:** 

```
Input: s = "abbaca"
Output: "ca"
Explanation: 
For example, in "abbaca" we could remove "bb" since the letters are adjacent and equal, and this is the only possible move.  The result of this move is that the string is "aaca", of which only "aa" is possible, so the final string is "ca".

```

 **Example 2:** 

```
Input: s = "azxxzy"
Output: "ay"

```

 

 **Constraints:** 

- 1 <= s.length <= 105
- s consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 13 ms (beats 84.42%)  
**Memory:** 45.7 MB (beats 94.23%)  
**Submitted:** 2026-12-14T03:12:36.133Z  

```java
// optimized
// sb also used as stack here
class Solution {
    public String removeDuplicates(String s) {

        StringBuilder st = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char curr = s.charAt(i);

            int len = st.length();

            if (len > 0 && st.charAt(len - 1) == curr) {
                st.deleteCharAt(len - 1);
            } else {
                st.append(curr);
            }
        }

        return st.toString();
    }
}

// class Solution {
//     public String removeDuplicates(String s) {
//         Stack<Character> st = new Stack<>();
//         StringBuilder res = new StringBuilder();
//         int len = s.length();
//         for (int i = 0; i < len; i++) {
//             char curr = s.charAt(i);
//             if (!st.isEmpty() && st.peek() == curr) {
//                 st.pop();
//             } else {
//                 st.push(curr);
//             }
//         }
//         while (!st.isEmpty()) {
//             res.insert(0, st.peek());
//             st.pop();
//         }
//         return res.toString();
//     }
// }

```

---

[View on LeetCode](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/)