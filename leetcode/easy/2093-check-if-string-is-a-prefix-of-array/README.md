# Check If String Is a Prefix of Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s` and an array of strings `words`, determine whether `s` is a **prefix string** of `words`.

A string `s` is a **prefix string** of `words` if `s` can be made by concatenating the first `k` strings in `words` for some **positive** `k` no larger than `words.length`.

Return `true` *if* `s` *is a **prefix string** of* `words` *, or* `false` *otherwise*.

 

 **Example 1:** 

```
Input: s = "iloveleetcode", words = ["i","love","leetcode","apples"]
Output: true
Explanation:
s can be made by concatenating "i", "love", and "leetcode" together.

```

 **Example 2:** 

```
Input: s = "iloveleetcode", words = ["apples","i","love","leetcode"]
Output: false
Explanation:
It is impossible to make s using a prefix of arr.
```

 

 **Constraints:** 

- `1 <= words.length <= 100`
- `1 <= words[i].length <= 20`
- `1 <= s.length <= 1000`
- `words[i]` and `s` consist of only lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.27%)  
**Memory:** 43.4 MB (beats 47.43%)  
**Submitted:** 2026-12-19T05:34:38.456Z  

```java
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int len = 0;

        for (String word : words) {
            if (!s.startsWith(word, len)) {
                return false;
            }

            len += word.length();

            if (len == s.length()) {
                return true;
            }
        }

        return false;
    }
}

// class Solution {
//     public boolean isPrefixString(String s, String[] words) {
//         int wordLen = words.length;
//         int len = 0;
//         int sLen = s.length();
//         if (s.charAt(0) != words[0].charAt(0))
//             return false;

//         for (int i = 0; i < wordLen; i++) {
//             if (len < sLen) {
//                 if (s.contains(words[i])) {
//                     len += words[i].length();
//                 } else {
//                     return false;
//                 }
//             } else {
//                 break;
//             }
//         }
//         return (len == sLen) ? true : false;
//     }
// }
```

---

[View on LeetCode](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/)