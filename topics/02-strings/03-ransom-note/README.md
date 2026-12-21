# Ransom Note

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#383 Ransom Note](https://leetcode.com/problems/ransom-note/) &nbsp;·&nbsp; **Topic:** Strings

[← Previous](../02-first-unique-character-in-a-string/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-isomorphic-strings/README.md)

## Problem

Given two strings `ransomNote` and `magazine`, return `true` if `ransomNote` can be built from the letters of `magazine`, where each letter of `magazine` can be used **only once**.

**Example 1**
```
Input:  ransomNote = "a", magazine = "b"
Output: false
```

**Example 2**
```
Input:  ransomNote = "aa", magazine = "ab"
Output: false
```

**Example 3**
```
Input:  ransomNote = "aa", magazine = "aab"
Output: true
```

**Constraints:** `1 <= ransomNote.length, magazine.length <= 10^5`; lowercase English letters only.

## Your task

1. Open [`RansomNote.java`](RansomNote.java) and write your code where it says `TODO`.
2. Run it from this folder: `java RansomNote.java` (or `./judge.sh RansomNote` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Think "supply and demand": the magazine supplies letters, the note demands them.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Count the magazine's letters, then consume one count per note letter. If a count goes negative, return false.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Character frequency (supply vs demand)**: count one string, consume with the other.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
supply[26] = counts of magazine
for c in ransomNote:
    supply[c-'a']--
    if supply[c-'a'] < 0: return false   // demanded more than available
return true
```

**Dry run** note `"aa"`, magazine `"ab"`: supply a:1 b:1 → use a → a:0 → use a → a:−1 → **false**.

**Complexity:** Time **O(m + n)**, Space **O(1)** (26 counters).

**Quick win:** if `ransomNote.length() > magazine.length()`, return false immediately.

**Why not `magazine.indexOf(c)` and delete?** Each delete or search is O(n), so O(n·m) total, too slow for 10⁵.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class RansomNote {

    public boolean canConstruct(String ransomNote, String magazine) {
        if (ransomNote.length() > magazine.length()) return false;
        int[] supply = new int[26];
        for (int i = 0; i < magazine.length(); i++) supply[magazine.charAt(i) - 'a']++;
        for (int i = 0; i < ransomNote.length(); i++) {
            if (--supply[ransomNote.charAt(i) - 'a'] < 0) return false;
        }
        return true;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: a / b
2. example 2: aa / ab
3. example 3: aa / aab
4. note longer than magazine
5. exact same letters, shuffled
6. [perf] 4000 z's from 104000-letter magazine
7. [perf] 4001 z's: one too many

</details>

---

[← Previous](../02-first-unique-character-in-a-string/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-isomorphic-strings/README.md)
