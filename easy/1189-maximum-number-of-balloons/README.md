# Maximum Number of Balloons

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `text`, you want to use the characters of `text` to form as many instances of the word **"balloon"** as possible.

You can use each character in `text` **at most once**. Return the maximum number of instances that can be formed.

 

Original
Java
**Example 1:**

```
Input: text = "nlaebolko"
Output: 1

```

**Example 2:**

```
Input: text = "loonbalxballpoon"
Output: 2

```

**Example 3:**

```
Input: text = "leetcode"
Output: 0

```

 

**Constraints:**

- 1 <= text.length <= 104
- text consists of lower case English letters only.

 

**Note:** This question is the same as 2287: Rearrange Characters to Make Target String.

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 43.60%)  
**Memory:** 43.2 MB (beats 37.44%)  
**Submitted:** 2026-12-28T17:51:55.648Z  

```java
class Solution {
    public int maxNumberOfBalloons(String text) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('b', 0);
        map.put('a', 0);
        map.put('l', 0);
        map.put('o', 0);
        map.put('n', 0);
        for (char ch : text.toCharArray()) {
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            }
        }
        int ans = Integer.MAX_VALUE;
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getKey() == 'b' || entry.getKey() == 'a' || entry.getKey() == 'n') {
                ans = Math.min(ans, entry.getValue());
            } else {
                ans = Math.min(ans, entry.getValue() / 2);
            }
        }

        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-number-of-balloons/)