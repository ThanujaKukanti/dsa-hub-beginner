# Power of Three

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#326 Power of Three](https://leetcode.com/problems/power-of-three/) &nbsp;·&nbsp; **Topic:** Recursion

[← Previous](../01-fibonacci-number/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-add-digits/README.md)

## Problem

Given an integer `n`, return `true` if it is a power of three, i.e. there exists an integer `x` with `n == 3^x`.

**Example 1**
```
Input:  n = 27
Output: true       (3^3)
```

**Example 2**
```
Input:  n = 0
Output: false
```

**Example 3**
```
Input:  n = -1
Output: false
```

**Constraints:** `-2^31 <= n <= 2^31 - 1`

**Follow-up:** without loops or recursion?

## Your task

1. Open [`PowerOfThree.java`](PowerOfThree.java) and write your code where it says `TODO`.
2. Run it from this folder: `java PowerOfThree.java` (or `./judge.sh PowerOfThree` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Recursive definition: n is a power of 3 if n == 1, or if n is divisible by 3 and n / 3 is a power of 3.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Don't forget non-positive numbers. For the follow-up: the largest power of 3 that fits in an int is 3^19 = 1162261467.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Shrink by one (linear recursion)**, with a math shortcut as the follow-up.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Recursive**
```
isPowerOfThree(n):
    if n == 1: return true          // 3^0
    if n <= 0 or n % 3 != 0: return false
    return isPowerOfThree(n / 3)
```
Each call divides by 3 → depth **O(log₃ n)** (at most ~20 for an int).

**Iterative (same idea, O(1) space)**
```
if n <= 0: return false
while n % 3 == 0: n /= 3
return n == 1
```

**Follow-up: no loops**
3 is prime, so the divisors of 3¹⁹ are exactly the powers of 3. So:
`n > 0 && 1162261467 % n == 0`.
(This trick only works because 3 is prime. It fails for, say, "power of 6".)

**Pitfalls**
- `n = 0`: `0 % 3 == 0`, so the iterative loop would spin forever. Check `n <= 0` first.
- Using `Math.log(n) / Math.log(3)` and checking for an integer is fragile because of floating-point error (`log(243)/log(3) = 4.999999…`).

**Complexity:** Time **O(log n)** (or O(1) for the trick), Space **O(log n)** recursive / O(1) iterative.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class PowerOfThree {

    public boolean isPowerOfThree(int n) {
        if (n == 1) return true;
        if (n <= 0 || n % 3 != 0) return false;
        return isPowerOfThree(n / 3);
    }
}
```

</details>

<details>
<summary><b>🧪 What the 9 tests check</b></summary>

1. example 1: 27
2. example 2: 0
3. example 3: -1
4. 1 = 3^0
5. 45 (divisible by 3, not a power)
6. 243 (float log trap)
7. largest: 3^19 = 1162261467
8. -27 (negative)
9. Integer.MAX_VALUE

</details>

---

[← Previous](../01-fibonacci-number/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-add-digits/README.md)
