# Climbing Stairs

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#70 Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) &nbsp;·&nbsp; **Topic:** Dynamic Programming (1-D)

[← Previous](../01-n-th-tribonacci-number/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-min-cost-climbing-stairs/README.md)

## Problem

You're climbing a staircase with `n` steps. Each time you can climb **1 or 2** steps. In how many distinct ways can you reach the top?

**Example 1**
```
Input:  n = 2
Output: 2          (1+1, 2)
```

**Example 2**
```
Input:  n = 3
Output: 3          (1+1+1, 1+2, 2+1)
```

**Constraints:** `1 <= n <= 45`

## Your task

1. Open [`ClimbingStairs.java`](ClimbingStairs.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ClimbingStairs.java` (or `./judge.sh ClimbingStairs` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Think about your **last** move to reach step n: it was either a 1-step from n−1 or a 2-step from n−2.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

`ways(n) = ways(n-1) + ways(n-2)`, with `ways(1) = 1`, `ways(2) = 2`. Compute it bottom-up with two variables.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**"Last move" counting** → Fibonacci-like 1-D DP.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Deriving the recurrence**

Every way to reach step n ends with either:
- a 1-step from step n−1 → `ways(n−1)` possibilities, or
- a 2-step from step n−2 → `ways(n−2)` possibilities.
These two groups don't overlap, so add them: `ways(n) = ways(n−1) + ways(n−2)`.

**Bottom-up, O(1) space**
```
if n <= 2: return n
a = 1 (ways(1)), b = 2 (ways(2))
for i in 3..n: (a, b) = (b, a + b)
return b
```

**Dry run** n = 5: 1, 2 → 3 → 5 → **8**.

**Complexity:** Time **O(n)**, Space **O(1)**. (Recursion without memo: O(2ⁿ). The n = 45 test will time out.)

**Follow-ups**
- Steps of {1, 2, 3} → Tribonacci-like.
- Arbitrary step sizes set S → `ways(n) = Σ ways(n − s)` for s in S (Level 2: *Combination Sum IV*).
- Some steps are broken → `ways(i) = 0` for broken i.
- n up to 10¹⁸ mod p → matrix exponentiation, O(log n).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ClimbingStairs {

    public int climbStairs(int n) {
        if (n <= 2) return n;
        int a = 1, b = 2;
        for (int i = 3; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: n=2
2. example 2: n=3
3. edge: n=1
4. n=5
5. n=10
6. [perf] max n=45 (plain recursion is too slow)

</details>

---

[← Previous](../01-n-th-tribonacci-number/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-min-cost-climbing-stairs/README.md)
