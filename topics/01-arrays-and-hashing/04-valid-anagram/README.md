# Valid Anagram

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#242 Valid Anagram](https://leetcode.com/problems/valid-anagram/) &nbsp;·&nbsp; **Topic:** Arrays & Hashing

[← Previous](../03-contains-duplicate/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-two-sum/README.md)

## Problem

Given two strings `s` and `t`, return `true` if `t` is an **anagram** of `s`, and `false` otherwise. An anagram uses exactly the same letters, the same number of times, possibly in a different order.

**Example 1**
```
Input:  s = "anagram", t = "nagaram"
Output: true
```

**Example 2**
```
Input:  s = "rat", t = "car"
Output: false
```

**Constraints:** `1 <= s.length, t.length <= 5 * 10^4`; `s` and `t` contain lowercase English letters only.

**Follow-up:** what if the inputs contain Unicode characters?

## Your task

1. Open [`ValidAnagram.java`](ValidAnagram.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ValidAnagram.java` (or `./judge.sh ValidAnagram` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

If the lengths differ, they can't be anagrams.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Count each letter of `s` (+1) and of `t` (−1) in an `int[26]`. What must every counter be at the end?

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Frequency counting** with a fixed-size array (`int[26]`), the fastest form of hashing when the alphabet is small.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: sort both** and compare → O(n log n). Simple, but not optimal.

**Approach 2: counting (optimal)**
```
if lengths differ → false
count[26] = 0
for i in 0..n-1:
    count[s[i]-'a']++
    count[t[i]-'a']--
return all counts are 0
```

**Dry run** `s="rat"`, `t="car"`: after the loop, r:+1, a:0, t:+1, c:−1 → not all zero → `false`.

**Complexity:** Time **O(n)**; Space **O(1)**, because the array has 26 slots whatever n is.

**Follow-up (Unicode):** the alphabet is no longer 26 letters, so use a `HashMap<Character, Integer>` (or `int[]` over code points if they're bounded). Same O(n) logic.

**Pitfall:** forgetting the length check. Without it, `"a"` vs `"ab"` would be indexed out of range in the combined loop.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ValidAnagram {

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) return false;
        }
        return true;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: anagram / nagaram
2. example 2: rat / car
3. different lengths: a / ab
4. same letters, different counts: aab / abb
5. single char equal: z / z
6. [perf] length 50000 reversed copy

</details>

---

[← Previous](../03-contains-duplicate/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-two-sum/README.md)
