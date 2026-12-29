# Minimum Lights to Illuminate a Road

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `lights` of length `n`, representing positions 0 through `n - 1` on a road.

For each position `i`:

- If lights[i] = v, where v > 0, there is a working bulb at position i that illuminates every position from max(0, i - v) to min(n - 1, i + v), inclusive.
- If lights[i] = 0, there is no working bulb at position i.

A position is **visible** if it is illuminated by **at least** one working bulb.

You may install **additional** bulbs at **any** positions. Each additional bulb installed at position `j` **illuminates** positions from `max(0, j - 1)` to `min(n - 1, j + 1)`, inclusive.

Return the minimum number of additional bulbs required to make **every** position on the road visible.

 

Original
Java
**Example 1:**

**Input:** lights = [0,0,0,0]

**Output:** 2

**Explanation:**

One optimal placement is:

- Install an additional bulb at position 1, illuminating positions [0, 1, 2].
- Install an additional bulb at position 3, illuminating positions [2, 3].

Therefore, the minimum number of additional bulbs required is 2.

**Example 2:**

**Input:** lights = [0,0,0,2,0]

**Output:** 1

**Explanation:**

- Since lights[3] = 2, the working bulb at position 3 illuminates positions [1, 2, 3, 4].
- Installing an additional bulb at position 1 illuminates positions [0, 1, 2], making every position visible.
- Therefore, the minimum number of additional bulbs required is 1.

 

**Constraints:**

- 1 <= n == lights.length <= 105
- 0 <= lights[i] <= n

## Solution

**Language:** Java  
**Runtime:** 11 ms (beats 46.81%)  
**Memory:** 194.4 MB (beats 17.02%)  
**Submitted:** 2026-12-29T09:17:10.296Z  

```java
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];
        int[] prefix = new int[n];

        for (int i = 0; i < n; i++) {
            if (lights[i] == 0)
                continue;

            int min = Math.max(0, i - lights[i]);
            int max = Math.min(n - 1, i + lights[i]);
            diff[min]++;
            if (max + 1 < n) {
                diff[max + 1]--;
            }
        }

        int count = 0;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += diff[i];
            prefix[i] = sum > 0 ? 1 : 0;
        }
        for (int i = 0; i < n; i++) {
            if (prefix[i] == 0) {
                int bulb = Math.min(i + 1, n - 1);

                int min = Math.max(0, bulb - 1);
                int max = Math.min(n - 1, bulb + 1);

                for (int j = min; j <= max; j++) {
                    prefix[j] = 1;
                }

                count++;
                i = max;
            }
        }

        return count;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/)