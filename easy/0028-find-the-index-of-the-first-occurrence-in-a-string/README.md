# Find the Index of the First Occurrence in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `needle` and `haystack`, return the index of the first occurrence of `needle` in `haystack`, or `-1` if `needle` is not part of `haystack`.

 

Original
Java
**Example 1:**

```
Input: haystack = "sadbutsad", needle = "sad"
Output: 0
Explanation: "sad" occurs at index 0 and 6.
The first occurrence is at index 0, so we return 0.

```

**Example 2:**

```
Input: haystack = "leetcode", needle = "leeto"
Output: -1
Explanation: "leeto" did not occur in "leetcode", so we return -1.

```

 

**Constraints:**

- 1 <= haystack.length, needle.length <= 104
- haystack and needle consist of only lowercase English characters.

## Solution

**Language:** Java  
**Runtime:** 198 ms (beats 5.29%)  
**Memory:** 42.4 MB (beats 76.93%)  
**Submitted:** 2026-12-01T07:13:07.614Z  

```java
class Solution {
    public int strStr(String haystack, String needle) {
        int res = -1;

        for (int i = 0; i < haystack.length(); i++) {
            int j = 0;
            int len = 0;

            for (int k = i; k < haystack.length(); k++) {
                char ch = haystack.charAt(k);

                if (j < needle.length() && ch == needle.charAt(j)) {
                    j++;
                    len++;
                } else {
                    break;
                }

                if (len == needle.length()) {
                    return i;
                }
            }
        }

        return res;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/)