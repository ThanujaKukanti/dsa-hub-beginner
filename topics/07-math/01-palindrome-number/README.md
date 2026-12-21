# Palindrome Number

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#9 Palindrome Number](https://leetcode.com/problems/palindrome-number/) &nbsp;·&nbsp; **Topic:** Math & Number Tricks

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-plus-one/README.md)

## Problem

Given an integer `x`, return `true` if `x` reads the same backward as forward.

**Example 1**
```
Input:  x = 121
Output: true
```

**Example 2**
```
Input:  x = -121
Output: false      (reads "121-" backward)
```

**Example 3**
```
Input:  x = 10
Output: false      (reads "01" backward)
```

**Constraints:** `-2^31 <= x <= 2^31 - 1`

**Follow-up:** solve it **without** converting the integer to a string.

## Your task

1. Open [`PalindromeNumber.java`](PalindromeNumber.java) and write your code where it says `TODO`.
2. Run it from this folder: `java PalindromeNumber.java` (or `./judge.sh PalindromeNumber` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Negative numbers are never palindromes. What about numbers ending in 0?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Reverse only the **second half** of the digits and compare it with the first half. That also avoids overflow.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Peel digits with `% 10` / `/ 10`**, the half-reversal trick.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**String version:** `String s = String.valueOf(x); compare with reverse`. O(d) time and space. Fine, but the follow-up forbids it.

**Full reversal:** reverse all digits into `rev` and compare with `x`. Works, but reversing something like 2,147,483,647 overflows an int (use long to be safe).

**Half reversal (optimal and overflow-free)**
```
if x < 0 or (x % 10 == 0 and x != 0): return false
rev = 0
while x > rev:
    rev = rev * 10 + x % 10
    x /= 10
return x == rev or x == rev / 10     // odd length: drop the middle digit
```

**Dry run**
- `1221`: (122, 1) → (12, 12) → stop → 12 == 12 ✓
- `12321`: (1232, 1) → (123, 12) → (12, 123) → stop → 12 == 123/10 ✓
- `10`: rejected early (ends in 0, not 0)

**Complexity:** Time **O(log₁₀ x)** (half the digits), Space **O(1)**.

**Why the "ends with 0" check?** Without it, `x = 10` gives x=1, rev=0 → then x=0, rev=1 → `0 == 1/10` → true ✗.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class PalindromeNumber {

    public boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;
        int rev = 0;
        while (x > rev) {
            rev = rev * 10 + x % 10;
            x /= 10;
        }
        return x == rev || x == rev / 10;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 9 tests check</b></summary>

1. example 1: 121
2. example 2: -121
3. example 3: 10
4. edge: 0
5. single digit 7
6. even length 1221
7. trailing zero 1210
8. big palindrome 2147447412
9. Integer.MAX_VALUE (overflow trap)

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-plus-one/README.md)
