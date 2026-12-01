# Capitalize the Title

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a string `title` consisting of one or more words separated by a single space, where each word consists of English letters.  **Capitalize**  the string by changing the capitalization of each word such that:

- If the length of the word is 1 or 2 letters, change all letters to lowercase.
- Otherwise, change the first letter to uppercase and the remaining letters to lowercase.

Return  *the  **capitalized*** `title`.

 

Original
Java
 **Example 1:** 

```
Input: title = "capiTalIze tHe titLe"
Output: "Capitalize The Title"
Explanation:
Since all the words have a length of at least 3, the first letter of each word is uppercase, and the remaining letters are lowercase.

```

 **Example 2:** 

```
Input: title = "First leTTeR of EACH Word"
Output: "First Letter of Each Word"
Explanation:
The word "of" has length 2, so it is all lowercase.
The remaining words have a length of at least 3, so the first letter of each remaining word is uppercase, and the remaining letters are lowercase.

```

 **Example 3:** 

```
Input: title = "i lOve leetcode"
Output: "i Love Leetcode"
Explanation:
The word "i" has length 1, so it is lowercase.
The remaining words have a length of at least 3, so the first letter of each remaining word is uppercase, and the remaining letters are lowercase.

```

 

 **Constraints:** 

- 1 <= title.length <= 100
- title consists of words separated by a single space without any leading or trailing spaces.
- Each word consists of uppercase and lowercase English letters and is non-empty.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 42.7 MB (beats 89.45%)  
**Submitted:** 2026-12-01T17:55:08.714Z  

```java
class Solution {
    public String capitalizeTitle(String title) {
        StringBuilder sb = new StringBuilder(title);
        int len = sb.length();
        int l = 0;

        for (int i = 0; i < len; i++) {
            char curr = sb.charAt(i);
            if (curr == ' ') {
                for (int k = i - 1; k >= l; k--)
                    sb.setCharAt(k, Character.toLowerCase(sb.charAt(k)));
                if (i - l > 2)
                    sb.setCharAt(l, Character.toUpperCase(sb.charAt(l)));
                l = i + 1;
            }
        }
        for (int k = len - 1; k >= l; k--)
            sb.setCharAt(k, Character.toLowerCase(sb.charAt(k)));
        if (len - l > 2)
            sb.setCharAt(l, Character.toUpperCase(sb.charAt(l)));

        return sb.toString();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/capitalize-the-title/)