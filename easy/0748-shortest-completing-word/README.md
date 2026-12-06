# Shortest Completing Word

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `licensePlate` and an array of strings `words`, find the **shortest completing** word in `words`.

A **completing** word is a word that **contains all the letters** in `licensePlate`. **Ignore numbers and spaces** in `licensePlate`, and treat letters as **case insensitive**. If a letter appears more than once in `licensePlate`, then it must appear in the word the same number of times or more.

For example, if `licensePlate`` = "aBc 12c"`, then it contains letters `'a'`, `'b'` (ignoring case), and `'c'` twice. Possible **completing** words are `"abccdef"`, `"caaacab"`, and `"cbca"`.

Return *the shortest **completing** word in *`words`*.* It is guaranteed an answer exists. If there are multiple shortest **completing** words, return the **first** one that occurs in `words`.

 

Original
Java
**Example 1:**

```
Input: licensePlate = "1s3 PSt", words = ["step","steps","stripe","stepple"]
Output: "steps"
Explanation: licensePlate contains letters 's', 'p', 's' (ignoring case), and 't'.
"step" contains 't' and 'p', but only contains 1 's'.
"steps" contains 't', 'p', and both 's' characters.
"stripe" is missing an 's'.
"stepple" is missing an 's'.
Since "steps" is the only word containing all the letters, that is the answer.

```

**Example 2:**

```
Input: licensePlate = "1s3 456", words = ["looks","pest","stew","show"]
Output: "pest"
Explanation: licensePlate only contains the letter 's'. All the words contain 's', but among these "pest", "stew", and "show" are shortest. The answer is "pest" because it is the word that appears earliest of the 3.

```

 

**Constraints:**

- 1 <= licensePlate.length <= 7
- licensePlate contains digits, letters (uppercase or lowercase), or space ' '.
- 1 <= words.length <= 1000
- 1 <= words[i].length <= 15
- words[i] consists of lower case English letters.

## Solution

**Language:** Java  
**Runtime:** 20 ms (beats 11.13%)  
**Memory:** 47.1 MB (beats 7.73%)  
**Submitted:** 2026-12-06T07:07:00.303Z  

```java
class Solution {
    public String shortestCompletingWord(String licensePlate, String[] words) {
        String best = "";
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : licensePlate.toCharArray()) {
            if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') {
                map.put(Character.toLowerCase(ch), map.getOrDefault(Character.toLowerCase(ch), 0) + 1);
            }
        }
        boolean valid = false;
        for (String s : words) {
            Map<Character, Integer> temp = new HashMap<>(map);
            for (char ch : s.toCharArray()) {
                if (temp.containsKey(Character.toLowerCase(ch))) {
                    temp.put(Character.toLowerCase(ch), temp.get(Character.toLowerCase(ch)) - 1);
                    if (temp.get(Character.toLowerCase(ch)) == 0) {
                        temp.remove(Character.toLowerCase(ch));
                    }
                }

            }
            if (temp.isEmpty()) {
                if (valid) {
                    if (s.length() < best.length()) {
                        best = s;
                    }
                } else {
                    best = s;
                    valid = true;
                }
            }
        }
        return best;

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/shortest-completing-word/)