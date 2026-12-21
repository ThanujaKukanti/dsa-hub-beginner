# Valid Perfect Square

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#367 Valid Perfect Square](https://leetcode.com/problems/valid-perfect-square/) &nbsp;·&nbsp; **Topic:** Binary Search

[← Previous](../05-sqrtx/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Given a positive integer `num`, return `true` if `num` is a **perfect square** (the square of some integer). Don't use `Math.sqrt` or similar built-ins.

**Example 1**
```
Input:  num = 16
Output: true
```

**Example 2**
```
Input:  num = 14
Output: false
```

**Constraints:** `1 <= num <= 2^31 - 1`

## Your task

1. Open [`ValidPerfectSquare.java`](ValidPerfectSquare.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ValidPerfectSquare.java` (or `./judge.sh ValidPerfectSquare` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Same as Sqrt(x), but you're looking for an exact `k * k == num`.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Binary search k in `[1, num]`, comparing `(long) k * k` with num.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Binary search on the answer** (exact match on k·k).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
lo = 1, hi = num
while lo <= hi:
    mid = lo + (hi - lo) / 2
    sq = (long) mid * mid
    if sq == num: return true
    if sq < num: lo = mid + 1
    else: hi = mid - 1
return false
```

**Complexity:** Time **O(log num)**, Space **O(1)**.

**Alternative math fact:** perfect squares are sums of consecutive odd numbers: 1, 1+3, 1+3+5, … → subtract 1, 3, 5, … until ≤ 0; it's a square iff you hit exactly 0. O(√n), a fun extra.

**Pitfall:** int overflow in `mid * mid` (see Sqrt(x)).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ValidPerfectSquare {

    public boolean isPerfectSquare(int num) {
        int lo = 1, hi = num;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            long sq = (long) mid * mid;
            if (sq == num) return true;
            if (sq < num) lo = mid + 1;
            else hi = mid - 1;
        }
        return false;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: 16
2. example 2: 14
3. edge: 1
4. 2
5. big square 2147395600
6. max int (overflow trap)
7. 808201 = 899^2

</details>

---

[← Previous](../05-sqrtx/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
