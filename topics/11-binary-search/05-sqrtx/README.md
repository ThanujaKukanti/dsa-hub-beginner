# Sqrt(x)

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#69 Sqrt(x)](https://leetcode.com/problems/sqrtx/) &nbsp;·&nbsp; **Topic:** Binary Search

[← Previous](../04-first-bad-version/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-valid-perfect-square/README.md)

## Problem

Given a non-negative integer `x`, return the **square root of x rounded down** to the nearest integer. You may **not** use any built-in exponent function or operator (`Math.sqrt`, `Math.pow`, `x ** 0.5`).

**Example 1**
```
Input:  x = 4
Output: 2
```

**Example 2**
```
Input:  x = 8
Output: 2          (sqrt(8) = 2.828…, rounded down)
```

**Constraints:** `0 <= x <= 2^31 - 1`

## Your task

1. Open [`SqrtX.java`](SqrtX.java) and write your code where it says `TODO`.
2. Run it from this folder: `java SqrtX.java` (or `./judge.sh SqrtX` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

The answer is the **largest k** with `k * k <= x`. As k grows, `k*k <= x` goes true, true, …, false, false. Binary search for the boundary.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Search k in `[0, x]` (or `[0, 46341]`). Use `long` for `k * k`, since 46341² overflows an int.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Binary search on the answer** (last k with k·k ≤ x).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Linear:** try k = 0, 1, 2… until k² > x → O(√x) ≈ 46,000 steps for the max input. Acceptable, but not what's asked.

**Binary search (O(log x))**
```
lo = 0, hi = x
while lo <= hi:
    mid = lo + (hi - lo) / 2
    if (long) mid * mid <= x: ans = mid; lo = mid + 1     // mid works, try bigger
    else: hi = mid - 1
return ans
```

**Dry run** x = 8: lo=0 hi=8 → mid=4 (16 > 8) → hi=3 → mid=1 (1 ≤ 8, ans=1) → lo=2 → mid=2 (4 ≤ 8, ans=2) → lo=3 → mid=3 (9 > 8) → hi=2 → stop → **2**.

**Complexity:** Time **O(log x)** (~31 steps), Space **O(1)**.

**Pitfalls:** `mid * mid` as int overflows for mid > 46340, which makes it negative and wrongly "≤ x". Either use long or compare `mid <= x / mid`.

**Follow-up:** Newton's method `r = (r + x / r) / 2` converges even faster (quadratically). Nice to mention.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class SqrtX {

    public int mySqrt(int x) {
        int lo = 0, hi = x, ans = 0;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if ((long) mid * mid <= x) {
                ans = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: 4
2. example 2: 8
3. edge: 0
4. edge: 1
5. just below a square: 15
6. perfect square: 2147395600 = 46340^2
7. max int (overflow trap)

</details>

---

[← Previous](../04-first-bad-version/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-valid-perfect-square/README.md)
