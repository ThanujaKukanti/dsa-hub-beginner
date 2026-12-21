# First Unique Character in a String

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#387 First Unique Character in a String](https://leetcode.com/problems/first-unique-character-in-a-string/) &nbsp;·&nbsp; **Topic:** Strings

[← Previous](../01-length-of-last-word/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-ransom-note/README.md)

## Problem

Given a string `s`, find the **first non-repeating character** and return its index. If it does not exist, return `-1`.

**Example 1**
```
Input:  s = "leetcode"
Output: 0          ('l' appears once and comes first)
```

**Example 2**
```
Input:  s = "loveleetcode"
Output: 2          ('v')
```

**Example 3**
```
Input:  s = "aabb"
Output: -1
```

**Constraints:** `1 <= s.length <= 10^5`; lowercase English letters only.

## Your task

1. Open [`FirstUniqueCharacter.java`](FirstUniqueCharacter.java) and write your code where it says `TODO`.
2. Run it from this folder: `java FirstUniqueCharacter.java` (or `./judge.sh FirstUniqueCharacter` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

You can't know whether a character is unique until you've seen the whole string. So two passes.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Pass 1: count every letter in `int[26]`. Pass 2: walk the string again and return the first index whose letter has count 1.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Character frequency array, two passes** (count, then answer).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Brute force:** for each index, scan the whole string to see whether its char appears elsewhere → O(n²).

**Two-pass counting (optimal)**
```
freq[26]
pass 1: for c in s: freq[c-'a']++
pass 2: for i in 0..n-1: if freq[s[i]-'a'] == 1: return i
return -1
```

**Dry run** `"loveleetcode"`: counts l:2 o:2 v:1 e:4 t:1 c:1 d:1. Second pass: l(2) o(2) **v(1) → index 2**.

**Complexity:** Time **O(n)** (two linear passes), Space **O(1)** (26 counters).

**Follow-up:** "What if the string is a stream you can only read once?" Keep counts plus a queue (or `LinkedHashMap`) of candidates in arrival order, and pop from the front while the front's count is > 1. That's *First Unique Number* (Level 2 discussion).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class FirstUniqueCharacter {

    public int firstUniqChar(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) freq[s.charAt(i) - 'a']++;
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 1) return i;
        }
        return -1;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: \"leetcode\"
2. example 2: \"loveleetcode\"
3. example 3: \"aabb\"
4. edge: single char \"z\"
5. unique at the end \"aabbc\"
6. [perf] n=100000, unique char is last

</details>

---

[← Previous](../01-length-of-last-word/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-ransom-note/README.md)
