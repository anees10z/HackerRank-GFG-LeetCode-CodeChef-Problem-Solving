# Evaluate Reverse Polish Notation

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an array of strings `tokens` that represents an arithmetic expression in a Reverse Polish Notation.

Evaluate the expression. Return *an integer that represents the value of the expression*.

 **Note** that:

- The valid operators are `'+'`, `'-'`, `'*'`, and `'/'`.
- Each operand may be an integer or another expression.
- The division between two integers always **truncates toward zero**.
- There will not be any division by zero.
- The input represents a valid arithmetic expression in a reverse polish notation.
- The answer and all the intermediate calculations can be represented in a **32-bit** integer.

 

Original
Java
 **Example 1:** 

```
Input: tokens = ["2","1","+","3","*"]
Output: 9
Explanation: ((2 + 1) * 3) = 9

```

 **Example 2:** 

```
Input: tokens = ["4","13","5","/","+"]
Output: 6
Explanation: (4 + (13 / 5)) = 6

```

 **Example 3:** 

```
Input: tokens = ["10","6","9","3","+","-11"," *","/","* ","17","+","5","+"]
Output: 22
Explanation: ((10 *(6 / ((9 + 3)* -11))) + 17) + 5
= ((10 *(6 / (12* -11))) + 17) + 5
= ((10 * (6 / -132)) + 17) + 5
= ((10 * 0) + 17) + 5
= (0 + 17) + 5
= 17 + 5
= 22

```

 

 **Constraints:** 

- `1 <= tokens.length <= 104`
- `tokens[i]` is either an operator: `"+"`, `"-"`, `"*"`, or `"/"`, or an integer in the range `[-200, 200]`.

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 96.61%)  
**Memory:** 44.3 MB (beats 97.37%)  
**Submitted:** 2026-12-25T13:36:59.696Z  

```java
class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> st = new ArrayDeque<>();
        int len = tokens.length;

        int ans = 0;
        for (int i = 0; i < len; i++) {
            String curr = tokens[i];
            int num1 = 0;
            int num2 = 0;
            switch (curr) {
                case "+":
                    num1 = st.pop();
                    num2 = st.pop();
                    ans = num1 + num2;
                    st.push(ans);
                    break;
                case "-":
                    num1 = st.pop();
                    num2 = st.pop();
                    ans = num2 - num1;
                    st.push(ans);
                    break;
                case "*":
                    num1 = st.pop();
                    num2 = st.pop();
                    ans = num1 * num2;
                    st.push(ans);
                    break;
                case "/":
                    num1 = st.pop();
                    num2 = st.pop();
                    ans = num2 / num1;
                    st.push(ans);
                    break;
                default:
                    st.push(Integer.parseInt(curr));
            }
        }
        return st.peek();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/evaluate-reverse-polish-notation/)