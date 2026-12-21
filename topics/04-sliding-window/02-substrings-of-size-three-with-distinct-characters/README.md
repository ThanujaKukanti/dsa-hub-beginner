# Substrings of Size Three with Distinct Characters

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1876 Substrings of Size Three with Distinct Characters](https://leetcode.com/problems/substrings-of-size-three-with-distinct-characters/) &nbsp;·&nbsp; **Topic:** Sliding Window

[← Previous](../01-maximum-average-subarray-i/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-contains-duplicate-ii/README.md)

## Problem

A string is **good** if it has no repeated characters. Given a string `s`, return the number of **good substrings of length three**. Each occurrence counts separately, even if the same substring appears several times.

**Example 1**
```
Input:  s = "xyzzaz"
Output: 1
Explanation: length-3 substrings are "xyz", "yzz", "zza", "zaz". Only "xyz" is good.
```

**Example 2**
```
Input:  s = "aababcabc"
Output: 4          ("abc", "bca", "cab", "abc")
```

**Constraints:** `1 <= s.length <= 100`, lowercase letters.

## Your task

1. Open [`DistinctSubstringsSizeThree.java`](DistinctSubstringsSizeThree.java) and write your code where it says `TODO`.
2. Run it from this folder: `java DistinctSubstringsSizeThree.java` (or `./judge.sh DistinctSubstringsSizeThree` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Slide a window of size 3 over the string. When are three characters all distinct?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

`a != b && b != c && a != c`. (For a general window size k, keep a count array of what's inside the window.)

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Fixed-size sliding window** with a distinctness check.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Direct check (window size 3)**
```
count = 0
for i in 0..n-3:
    a, b, c = s[i], s[i+1], s[i+2]
    if a != b and b != c and a != c: count++
```

**General version for any k (important pattern)**
Keep `freq[26]` for the current window and `dups` = number of letters whose count is ≥ 2.
- char enters: `if (++freq[c] == 2) dups++`
- char leaves: `if (--freq[c] == 1) dups--`
- the window is good when `dups == 0`.

That stays O(n) for any k, while checking each window from scratch would be O(n·k).

**Dry run** `"xyzzaz"`: xyz ✓, yzz ✗, zza ✗, zaz ✗ → **1**.

**Complexity:** Time **O(n)**, Space **O(1)**.

**Edge case:** `n < 3` → 0 windows → answer 0 (the loop doesn't run).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class DistinctSubstringsSizeThree {

    public int countGoodSubstrings(String s) {
        int count = 0;
        for (int i = 0; i + 2 < s.length(); i++) {
            char a = s.charAt(i), b = s.charAt(i + 1), c = s.charAt(i + 2);
            if (a != b && b != c && a != c) count++;
        }
        return count;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: xyzzaz
2. example 2: aababcabc
3. edge: shorter than 3 (\"ab\")
4. edge: exactly 3 distinct
5. first == third: aba
6. all same: aaaa

</details>

---

[← Previous](../01-maximum-average-subarray-i/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-contains-duplicate-ii/README.md)
