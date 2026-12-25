# Bulb Switcher

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

There are `n` bulbs that are initially off. You first turn on all the bulbs, then you turn off every second bulb.

On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on). For the `ith` round, you toggle every `i` bulb. For the `nth` round, you only toggle the last bulb.

Return *the number of bulbs that are on after `n` rounds*.

 

Original
Java
 **Example 1:** 

```
Input: n = 3
Output: 1
Explanation: At first, the three bulbs are [off, off, off].
After the first round, the three bulbs are [on, on, on].
After the second round, the three bulbs are [on, off, on].
After the third round, the three bulbs are [on, off, off]. 
So you should return 1 because there is only one bulb is on.
```

 **Example 2:** 

```
Input: n = 0
Output: 0

```

 **Example 3:** 

```
Input: n = 1
Output: 1

```

 

 **Constraints:** 

- `0 <= n <= 109`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 41.5 MB (beats 48.81%)  
**Submitted:** 2026-12-25T13:34:27.700Z  

```java
class Solution {
   public int bulbSwitch(int n) {
       return (int) Math.sqrt(n);
   }
}
// Brute force
// class Solution {
//     public int bulbSwitch(int n) {
//         if (n == 0)
//             return 0;
//         if (n == 1 || n == 2 || n == 3)
//             return 1;

//         boolean[] bulbs = new boolean[n + 1];
//         int count = 0;

//         for (int i = 1; i <= n; i++) {
//             for (int j = i; j < n + 1; j += i) {
//                 if (i == 1) {
//                     bulbs[j] = true;
//                 } else if (i == 2) {
//                     bulbs[j] = false;
//                 } else if (i == 3) {
//                     if (bulbs[j])
//                         bulbs[j] = false;
//                     else
//                         bulbs[j] = true;
//                 } else if (i == n) {
//                     if (bulbs[n]) {
//                         bulbs[n] = false;
//                     } else
//                         bulbs[n] = true;
//                     break;
//                 } else {
//                     if (bulbs[j]) {
//                         bulbs[j] = false;
//                     } else
//                         bulbs[j] = true;
//                 }
//             }
//         }

//         for (boolean on : bulbs) {
//             if (on)
//                 count++;
//         }

//         return count;
//     }
// }

```

---

[View on LeetCode](https://leetcode.com/problems/bulb-switcher/)