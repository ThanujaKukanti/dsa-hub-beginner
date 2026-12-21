# Roman to Integer

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#13 Roman to Integer](https://leetcode.com/problems/roman-to-integer/) &nbsp;·&nbsp; **Topic:** Strings

[← Previous](../04-isomorphic-strings/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Roman numerals use `I=1, V=5, X=10, L=50, C=100, D=500, M=1000`. Symbols are written largest to smallest from left to right, **except** six subtractive cases where a smaller symbol comes before a larger one:
`IV=4, IX=9, XL=40, XC=90, CD=400, CM=900`.

Given a valid Roman numeral `s`, convert it to an integer.

**Example 1**
```
Input:  s = "III"
Output: 3
```

**Example 2**
```
Input:  s = "LVIII"
Output: 58         (L=50, V=5, III=3)
```

**Example 3**
```
Input:  s = "MCMXCIV"
Output: 1994       (M=1000, CM=900, XC=90, IV=4)
```

**Constraints:** `1 <= s.length <= 15`, `s` is a valid Roman numeral in `[1, 3999]`.

## Your task

1. Open [`RomanToInteger.java`](RomanToInteger.java) and write your code where it says `TODO`.
2. Run it from this folder: `java RomanToInteger.java` (or `./judge.sh RomanToInteger` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

When is a symbol subtracted instead of added? Compare it with the symbol right after it.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Add every value, except when a value is smaller than the next one: then subtract it.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Symbol table + look-ahead rule.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Key rule:** a symbol is subtracted exactly when the **next** symbol is larger (`I` before `V` in `IV`). Otherwise it's added.

**Algorithm**
```
total = 0
for i in 0..n-1:
    v = value(s[i])
    if i+1 < n and v < value(s[i+1]): total -= v
    else: total += v
```

**Dry run** `"MCMXCIV"`

| symbol | value | next | action | total |
|---|---|---|---|---|
| M | 1000 | C(100) | + | 1000 |
| C | 100 | M(1000) | − | 900 |
| M | 1000 | X | + | 1900 |
| X | 10 | C(100) | − | 1890 |
| C | 100 | I | + | 1990 |
| I | 1 | V(5) | − | 1989 |
| V | 5 | - | + | **1994** |

**Complexity:** Time **O(n)**, Space **O(1)**.

**Implementation tip:** a `switch` (or an `int[128]` table indexed by the char) is faster than a `HashMap<Character,Integer>`, though both are O(1).

**Follow-up:** *Integer to Roman* (Level 2), a greedy over the 13 values including the subtractive pairs.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class RomanToInteger {

    private static int value(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            default:  return 1000;   // 'M'
        }
    }

    public int romanToInt(String s) {
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            int v = value(s.charAt(i));
            if (i + 1 < s.length() && v < value(s.charAt(i + 1))) total -= v;
            else total += v;
        }
        return total;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: III
2. example 2: LVIII
3. example 3: MCMXCIV
4. all subtractive: CDXLIV
5. IX
6. edge: smallest I
7. edge: largest MMMCMXCIX

</details>

---

[← Previous](../04-isomorphic-strings/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
