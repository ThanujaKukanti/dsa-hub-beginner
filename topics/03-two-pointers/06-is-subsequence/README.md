# Is Subsequence

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#392 Is Subsequence](https://leetcode.com/problems/is-subsequence/) &nbsp;·&nbsp; **Topic:** Two Pointers

[← Previous](../05-merge-sorted-array/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Given strings `s` and `t`, return `true` if `s` is a **subsequence** of `t`: you can delete some (or no) characters of `t`, without reordering the rest, to get `s`.

**Example 1**
```
Input:  s = "abc", t = "ahbgdc"
Output: true
```

**Example 2**
```
Input:  s = "axc", t = "ahbgdc"
Output: false
```

**Constraints:** `0 <= s.length <= 100`, `0 <= t.length <= 10^4`, lowercase letters.

**Follow-up:** many incoming `s` strings (say 10⁹) checked against the same `t`. How would you change the approach?

## Your task

1. Open [`IsSubsequence.java`](IsSubsequence.java) and write your code where it says `TODO`.
2. Run it from this folder: `java IsSubsequence.java` (or `./judge.sh IsSubsequence` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Walk through `t` once. Keep a pointer into `s` that only advances when the characters match.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Two inputs, one pointer each** (greedy matching).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Greedy two pointers**

Matching each character of `s` at the **earliest** possible position in `t` is always safe: it leaves the most of `t` for the remaining characters.

```
i = 0 (in s), j = 0 (in t)
while i < len(s) and j < len(t):
    if s[i] == t[j]: i++
    j++
return i == len(s)
```

**Dry run** `s="abc"`, `t="ahbgdc"`: a=a (i=1), h, b=b (i=2), g, d, c=c (i=3) → **true**.

**Complexity:** Time **O(|t|)**, Space **O(1)**.

**Edge cases:** empty `s` is a subsequence of anything (true), even of an empty `t`.

**Follow-up (many queries):** preprocess `t` once: for each letter, store the sorted list of its positions in `t`. For each query, binary-search the next position of each letter after the current one. That costs **O(|s| log |t|)** per query instead of O(|t|). (Binary search on lists: topic 11.)

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class IsSubsequence {

    public boolean isSubsequence(String s, String t) {
        int i = 0, j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) i++;
            j++;
        }
        return i == s.length();
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: abc / ahbgdc
2. example 2: axc / ahbgdc
3. edge: empty s
4. edge: both empty
5. edge: empty t
6. order matters: ba / ab
7. repeated letters: aaa / abaca

</details>

---

[← Previous](../05-merge-sorted-array/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
