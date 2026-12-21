# Backspace String Compare

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#844 Backspace String Compare](https://leetcode.com/problems/backspace-string-compare/) &nbsp;·&nbsp; **Topic:** Stack

[← Previous](../03-remove-all-adjacent-duplicates-in-string/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-implement-queue-using-stacks/README.md)

## Problem

Given two strings `s` and `t`, return `true` if they are equal when both are typed into empty text editors. `'#'` means a **backspace**. Backspacing an empty text keeps it empty.

**Example 1**
```
Input:  s = "ab#c", t = "ad#c"
Output: true       (both become "ac")
```

**Example 2**
```
Input:  s = "ab##", t = "c#d#"
Output: true       (both become "")
```

**Example 3**
```
Input:  s = "a#c", t = "b"
Output: false      ("c" vs "b")
```

**Constraints:** `1 <= s.length, t.length <= 200`; lowercase letters and `'#'`.

**Follow-up:** O(n) time and **O(1)** space?

## Your task

1. Open [`BackspaceStringCompare.java`](BackspaceStringCompare.java) and write your code where it says `TODO`.
2. Run it from this folder: `java BackspaceStringCompare.java` (or `./judge.sh BackspaceStringCompare` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Simulate typing: letters push, '#' pops (if not empty). Compare the two results.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

O(1) space: read both strings from the **end**. Keep a counter of pending backspaces to skip characters.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Stack simulation**, then **two pointers from the end with a skip counter** for O(1) space.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: build both (stack)**
```
build(str): sb = ""
            for c in str: if c == '#': delete last char if any; else append c
            return sb
return build(s).equals(build(t))
```
O(n + m) time, O(n + m) space.

**Approach 2: backwards with skip counters (O(1) space)**

A `#` only affects characters to its **left**, so scanning right-to-left you always know whether the current char survives:
```
i = len(s)-1, j = len(t)-1
loop:
    i = next surviving index in s from i (walk left; '#' → skip++; letter with skip>0 → skip--)
    j = same for t
    if both < 0: return true
    if one < 0 or s[i] != t[j]: return false
    i--, j--
```

**Dry run (approach 2)** `"ab##"` vs `"c#d#"`: s: `#` skip=1, `#` skip=2, `b` skip→1, `a` skip→0 → i=-1. t: `#` skip 1, `d` → 0, `#` skip 1, `c` → 0 → j=-1 → both done → **true**.

**Complexity:** Time **O(n + m)**; Space O(n + m) for approach 1, **O(1)** for approach 2.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class BackspaceStringCompare {

    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1, j = t.length() - 1;
        while (true) {
            i = nextValid(s, i);
            j = nextValid(t, j);
            if (i < 0 && j < 0) return true;
            if (i < 0 || j < 0 || s.charAt(i) != t.charAt(j)) return false;
            i--;
            j--;
        }
    }

    // index of the next character (walking left from i) that survives the backspaces, or -1
    private static int nextValid(String str, int i) {
        int skip = 0;
        while (i >= 0) {
            if (str.charAt(i) == '#') skip++;
            else if (skip > 0) skip--;
            else return i;
            i--;
        }
        return -1;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: ab#c / ad#c
2. example 2: ab## / c#d#
3. example 3: a#c / b
4. backspace on empty: ### / #
5. different lengths after typing: a / aa#a
6. bxj##tw / bxo#j##tw
7. nzp#o#g / b#nzp#o#g

</details>

---

[← Previous](../03-remove-all-adjacent-duplicates-in-string/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-implement-queue-using-stacks/README.md)
