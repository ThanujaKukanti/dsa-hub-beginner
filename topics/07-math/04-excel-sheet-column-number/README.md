# Excel Sheet Column Number

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#171 Excel Sheet Column Number](https://leetcode.com/problems/excel-sheet-column-number/) &nbsp;·&nbsp; **Topic:** Math & Number Tricks

[← Previous](../03-happy-number/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Given a string `columnTitle` as it appears in an Excel sheet, return its column number.
```
A -> 1    B -> 2   ...   Z -> 26
AA -> 27  AB -> 28 ...   AZ -> 52   BA -> 53 ...
```

**Example 1**
```
Input:  "A"
Output: 1
```

**Example 2**
```
Input:  "AB"
Output: 28
```

**Example 3**
```
Input:  "ZY"
Output: 701
```

**Constraints:** `1 <= columnTitle.length <= 7`, uppercase letters, `columnTitle` is in `["A", "FXSHRXW"]` (fits in an int).

## Your task

1. Open [`ExcelColumnNumber.java`](ExcelColumnNumber.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ExcelColumnNumber.java` (or `./judge.sh ExcelColumnNumber` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

It's like reading a number in base 26, except the digits go from 1 (A) to 26 (Z) instead of 0 to 25.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Left to right: `result = result * 26 + (ch - 'A' + 1)`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Horner's rule for base conversion** (base 26 with digits 1..26).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Think base 10 first:** "472" = ((4)·10 + 7)·10 + 2. Each new digit shifts everything left by multiplying by 10.

**Same for Excel with base 26** and digit values A=1 … Z=26:
```
result = 0
for ch in title:
    result = result * 26 + (ch - 'A' + 1)
```

**Dry run** `"ZY"`: 0·26 + 26 = 26 → 26·26 + 25 = **701**.

**Complexity:** Time **O(L)**, Space **O(1)** (L ≤ 7).

**Why is it "1..26", not "0..25"?** There's no zero digit in Excel columns. That's why the reverse problem (*Excel Sheet Column Title*, Level 2) needs `n--` before each `% 26`, a classic trap.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ExcelColumnNumber {

    public int titleToNumber(String columnTitle) {
        int result = 0;
        for (int i = 0; i < columnTitle.length(); i++) {
            result = result * 26 + (columnTitle.charAt(i) - 'A' + 1);
        }
        return result;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: A
2. example 2: AB
3. example 3: ZY
4. Z
5. AA
6. AAA
7. max: FXSHRXW

</details>

---

[← Previous](../03-happy-number/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
