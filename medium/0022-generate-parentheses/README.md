# Generate Parentheses

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given `n` pairs of parentheses, write a function to *generate all combinations of well-formed parentheses*.

 

Original
Java
**Example 1:**

```
Input:int n = 3;Output: ["((()))","(()())","(())()","()(())","()()()"]

```

**Example 2:**

```
Input:int n = 1;Output: ["()"]

```

 

**Constraints:**

- 1 <= n <= 8

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 43.5 MB (beats 96.72%)  
**Submitted:** 2026-12-24T06:55:35.336Z  

```java
class Solution {
    List<String> ans = new ArrayList<>();

    public void f(int idx, int oc, int cc, int n, char[] ar) {
        if (idx == 2 * n) {
            ans.add(new String(ar));
            return;
        }

        if (oc < n) {
            ar[idx] = '(';
            f(idx + 1, oc + 1, cc, n, ar);
        }

        if (cc < oc) {
            ar[idx] = ')';
            f(idx + 1, oc, cc + 1, n, ar);
        }
    }

    public List<String> generateParenthesis(int n) {
        char[] ar = new char[2 * n];
        f(0, 0, 0, n, ar);
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/generate-parentheses/)