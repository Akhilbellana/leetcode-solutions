# Concatenate Non-Zero Digits and Multiply by Sum I

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer `n`.

Form a new integer `x` by concatenating all the **non-zero digits** of `n` in their original order. If there are no **non-zero** digits, `x = 0`.

Let `sum` be the **sum of digits** in `x`.

Return an integer representing the value of `x * sum`.

 

Original
Java
**Example 1:**

**Input:** n = 10203004

**Output:** 12340

**Explanation:**

- The non-zero digits are 1, 2, 3, and 4. Thus, x = 1234.
- The sum of digits is sum = 1 + 2 + 3 + 4 = 10.
- Therefore, the answer is x * sum = 1234 * 10 = 12340.

**Example 2:**

**Input:** n = 1000

**Output:** 1

**Explanation:**

- The non-zero digit is 1, so x = 1 and sum = 1.
- Therefore, the answer is x * sum = 1 * 1 = 1.

 

**Constraints:**

- 0 <= n <= 109

## Solution

**Language:** Java  
**Runtime:** 8 ms (beats 5.21%)  
**Memory:** 42.5 MB (beats 13.34%)  
**Submitted:** 2026-12-07T06:30:59.614Z  

```java
class Solution {
    public long sumAndMultiply(int n) {
        int sum = 0;
        int num = n;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        String s = "";
        StringBuilder sb = new StringBuilder(String.valueOf(n));
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) != '0') {
                s += sb.charAt(i);
            }
        }
        if (s.isEmpty()) {
            return 0;
        }
        Long x = Long.parseLong(s);
        return x * sum;

    }

}
```

---

[View on LeetCode](https://leetcode.com/problems/concatenate-non-zero-digits-and-multiply-by-sum-i/)