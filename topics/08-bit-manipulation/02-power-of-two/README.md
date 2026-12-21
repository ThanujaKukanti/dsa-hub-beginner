# Power of Two

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#231 Power of Two](https://leetcode.com/problems/power-of-two/) &nbsp;·&nbsp; **Topic:** Bit Manipulation

[← Previous](../01-number-of-1-bits/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-single-number/README.md)

## Problem

Given an integer `n`, return `true` if it is a power of two, i.e. there exists an integer `x` such that `n == 2^x`.

**Example 1**
```
Input:  n = 1
Output: true       (2^0)
```

**Example 2**
```
Input:  n = 16
Output: true
```

**Example 3**
```
Input:  n = 3
Output: false
```

**Constraints:** `-2^31 <= n <= 2^31 - 1`

**Follow-up:** without loops or recursion.

## Your task

1. Open [`PowerOfTwo.java`](PowerOfTwo.java) and write your code where it says `TODO`.
2. Run it from this folder: `java PowerOfTwo.java` (or `./judge.sh PowerOfTwo` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

What do powers of two look like in binary? 1, 10, 100, 1000…

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Exactly one bit is set. `n & (n - 1)` removes the lowest set bit: what's left if there was only one?

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Power of two ⇔ exactly one set bit**: `n > 0 && (n & (n - 1)) == 0`.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Loop version:** while `n % 2 == 0`, divide by 2; check you end at 1. O(log n).

**Bit trick (O(1), no loops)**
A power of two has exactly one 1-bit. Removing the lowest set bit (`n & (n-1)`) must leave 0:
```
16 = 10000 → 16 & 15 = 10000 & 01111 = 0      ✓
12 = 01100 → 12 & 11 = 01100 & 01011 = 01000  ✗
```
```
return n > 0 && (n & (n - 1)) == 0
```

**Why `n > 0`?** `0 & -1 = 0` would wrongly pass, and `Integer.MIN_VALUE` (`1000…0`) also has exactly one bit set but is negative.

**Alternative:** `n > 0 && (n & -n) == n` (the lowest set bit is the whole number).

**Complexity:** Time **O(1)**, Space **O(1)**.

**Related:** Power of Three (topic 09) has no bit trick. There you use a loop, recursion, or "the largest power of 3 that fits in an int is divisible by n".

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class PowerOfTwo {

    public boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 8 tests check</b></summary>

1. example 1: 1
2. example 2: 16
3. example 3: 3
4. edge: 0
5. edge: negative -16
6. edge: Integer.MIN_VALUE
7. largest: 2^30
8. 2^30 + 1

</details>

---

[← Previous](../01-number-of-1-bits/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-single-number/README.md)
