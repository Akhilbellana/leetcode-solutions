# Maximum Population Year

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a 2D integer array `logs` where each `logs[i] = [birthi, deathi]` indicates the birth and death years of the `ith` person.

The **population** of some year `x` is the number of people alive during that year. The `ith` person is counted in year `x`'s population if `x` is in the **inclusive** range `[birthi, deathi - 1]`. Note that the person is **not** counted in the year that they die.

Return *the **earliest** year with the **maximum population***.

 

Original
Java
**Example 1:**

```
Input: logs = [[1993,1999],[2000,2010]]
Output: 1993
Explanation: The maximum population is 1, and 1993 is the earliest year with this population.

```

**Example 2:**

```
Input: logs = [[1950,1961],[1960,1971],[1970,1981]]
Output: 1960
Explanation: 
The maximum population is 2, and it had happened in years 1960 and 1970.
The earlier year between them is 1960.
```

 

**Constraints:**

- 1 <= logs.length <= 100
- 1950 <= birthi < deathi <= 2050

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 50.69%)  
**Memory:** 43.3 MB (beats 22.08%)  
**Submitted:** 2026-12-29T10:23:59.701Z  

```java
class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] prefix = new int[2051];
        int[] diff = new int[2051];
        for (int i = 0; i < logs.length; i++) {
            int b = logs[i][0];
            int d = logs[i][1];
            diff[b]++;
            if (d + 1 < diff.length) {
                diff[d]--;
            }
        }
        int res = 1950;
        prefix[1950] = diff[1950];
        int max = prefix[1950];
        for (int i = 1951; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + diff[i];
            if (prefix[i] > max) {
                max = prefix[i];
                res = i;
            }
        }
        return res;

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-population-year/)