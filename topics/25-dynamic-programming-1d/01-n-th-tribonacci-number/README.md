# N-th Tribonacci Number

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1137 N-th Tribonacci Number](https://leetcode.com/problems/n-th-tribonacci-number/) &nbsp;·&nbsp; **Topic:** Dynamic Programming (1-D)

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-climbing-stairs/README.md)

## Problem

The Tribonacci sequence is defined as `T(0) = 0`, `T(1) = 1`, `T(2) = 1`, and `T(n + 3) = T(n) + T(n + 1) + T(n + 2)` for `n >= 0`. Given `n`, return `T(n)`.

**Example 1**
```
Input:  n = 4
Output: 4          (T(3) = 0 + 1 + 1 = 2, T(4) = 1 + 1 + 2 = 4)
```

**Example 2**
```
Input:  n = 25
Output: 1389537
```

**Constraints:** `0 <= n <= 37` (the answer fits in a 32-bit int).

## Your task

1. Open [`NthTribonacci.java`](NthTribonacci.java) and write your code where it says `TODO`.
2. Run it from this folder: `java NthTribonacci.java` (or `./judge.sh NthTribonacci` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Plain recursion makes three calls per level (about 3ⁿ calls). Each value depends only on the previous three.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Keep three rolling variables `a, b, c` and shift them forward n − 2 times.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Linear recurrence over the last k states** (bottom-up DP with rolling variables).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Recursion without memo:** T(37) needs ~3³⁷/… billions of calls → far too slow (the [perf] test catches it).

**Bottom-up with three variables**
```
if n == 0: return 0
if n <= 2: return 1
a, b, c = 0, 1, 1                 // T(0), T(1), T(2)
repeat n - 2 times: (a, b, c) = (b, c, a + b + c)
return c
```

**Dry run** n = 4: (0,1,1) → (1,1,2) → (1,2,4) → **4**.

**Complexity:** Time **O(n)**, Space **O(1)**.

**Same shape as:** Fibonacci (2 terms), Climbing Stairs (1 or 2 steps), "climb with 1, 2 or 3 steps" (this exact recurrence).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class NthTribonacci {

    public int tribonacci(int n) {
        if (n == 0) return 0;
        if (n <= 2) return 1;
        int a = 0, b = 1, c = 1;
        for (int i = 3; i <= n; i++) {
            int d = a + b + c;
            a = b;
            b = c;
            c = d;
        }
        return c;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: n=4
2. example 2: n=25
3. base: n=0
4. base: n=1
5. base: n=2
6. [perf] max n=37 (plain recursion is too slow)

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-climbing-stairs/README.md)
