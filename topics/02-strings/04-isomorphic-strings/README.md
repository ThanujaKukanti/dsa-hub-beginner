# Isomorphic Strings

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#205 Isomorphic Strings](https://leetcode.com/problems/isomorphic-strings/) &nbsp;·&nbsp; **Topic:** Strings

[← Previous](../03-ransom-note/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-roman-to-integer/README.md)

## Problem

Two strings `s` and `t` are **isomorphic** if the characters in `s` can be replaced to get `t`, such that:
- every occurrence of a character is replaced by the same character,
- no two different characters map to the same character (a character may map to itself).

Return `true` if `s` and `t` are isomorphic.

**Example 1**
```
Input:  s = "egg", t = "add"
Output: true          (e→a, g→d)
```

**Example 2**
```
Input:  s = "foo", t = "bar"
Output: false         (o would need to map to both a and r)
```

**Example 3**
```
Input:  s = "paper", t = "title"
Output: true
```

**Constraints:** `1 <= s.length <= 5 * 10^4`, `t.length == s.length`; any valid ASCII characters.

## Your task

1. Open [`IsomorphicStrings.java`](IsomorphicStrings.java) and write your code where it says `TODO`.
2. Run it from this folder: `java IsomorphicStrings.java` (or `./judge.sh IsomorphicStrings` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Keep a map from characters of `s` to characters of `t`. Is that enough? Try `s = "badc"`, `t = "baba"`.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

You need the mapping to work in **both** directions: two maps, `s→t` and `t→s`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**One-to-one character mapping (bijection)** with two lookup arrays.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Why one map is not enough**

With only `s→t`: `s="badc"`, `t="baba"` gives b→b, a→a, d→b, c→a. Every `s` character maps consistently, but `b` and `d` both map to `b`, which the rules forbid. So also track `t→s`.

**Algorithm**
```
sToT[256], tToS[256] (0 = not mapped yet)
for i:
    a = s[i], b = t[i]
    if neither is mapped: map a→b and b→a
    else if sToT[a] != b or tToS[b] != a: return false
return true
```

**Dry run** `"foo"` / `"bar"`: f↔b, o↔a, then o must map to r but already maps to a → **false**.

**Complexity:** Time **O(n)**, Space **O(1)** (two arrays of 256).

**Alternative trick:** compare the index of first occurrence: for every i, `s.indexOf(s[i]) == t.indexOf(t[i])`. Elegant, but O(n²). Or store "last seen position" for each char in both strings and compare them at each step, which is O(n).

**Pitfall:** using 0 as "unmapped" breaks if the strings can contain the NUL character `'\0'`. Fine for this problem; in general use `-1` or a HashMap.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class IsomorphicStrings {

    public boolean isIsomorphic(String s, String t) {
        int[] sToT = new int[256], tToS = new int[256];
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i), b = t.charAt(i);
            if (sToT[a] == 0 && tToS[b] == 0) {
                sToT[a] = b;
                tToS[b] = a;
            } else if (sToT[a] != b || tToS[b] != a) {
                return false;
            }
        }
        return true;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: egg / add
2. example 2: foo / bar
3. example 3: paper / title
4. two letters -> same letter: badc / baba
5. self-mapping allowed: ab / ab
6. digits and symbols: 13 / 42
7. edge: single chars a / z

</details>

---

[← Previous](../03-ransom-note/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-roman-to-integer/README.md)
