# Fibonacci Number

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#509 Fibonacci Number](https://leetcode.com/problems/fibonacci-number/) &nbsp;·&nbsp; **Topic:** Recursion

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-power-of-three/README.md)

## Problem

The Fibonacci numbers are defined as `F(0) = 0`, `F(1) = 1`, and `F(n) = F(n - 1) + F(n - 2)` for `n > 1`. Given `n`, calculate `F(n)`.

**Example 1**
```
Input:  n = 2
Output: 1          (F(2) = F(1) + F(0) = 1 + 0)
```

**Example 2**
```
Input:  n = 4
Output: 3          (0, 1, 1, 2, 3)
```

**Constraints:** `0 <= n <= 30`

*Extra challenge in this repo:* one test asks for `F(45)` (still fits in an int). The plain exponential recursion takes far too long for it.

## Your task

1. Open [`FibonacciNumber.java`](FibonacciNumber.java) and write your code where it says `TODO`.
2. Run it from this folder: `java FibonacciNumber.java` (or `./judge.sh FibonacciNumber` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Write the recursion straight from the definition first. Then count how many calls `fib(45)` makes.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Remember each answer (memo), or build it bottom-up with two variables: `prev` and `cur`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Branching recursion → memoisation → iteration** (the path from recursion to DP).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**1. Plain recursion: O(2ⁿ)**
```java
int fib(int n) { return n < 2 ? n : fib(n - 1) + fib(n - 2); }
```
`fib(45)` makes about 3.7 billion calls. That's why the [perf] test fails with this version.

**2. Memoisation (top-down DP): O(n) time, O(n) space**
Store `memo[n]` the first time you compute it; later calls return it instantly.

**3. Iteration (bottom-up DP): O(n) time, O(1) space**
```
if n < 2: return n
prev = 0, cur = 1
repeat n-1 times: (prev, cur) = (cur, prev + cur)
return cur
```

**Dry run** n = 5: (0,1) → (1,1) → (1,2) → (2,3) → (3,5) → **5**.

**Complexity of the final version:** Time **O(n)**, Space **O(1)**.

**Follow-ups**
- **O(log n):** matrix exponentiation `[[1,1],[1,0]]^n`, or the fast-doubling formulas. Worth mentioning for "n up to 10¹⁸ mod p".
- **Overflow:** F(47) exceeds int, so use long (F(92) is the last one that fits).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class FibonacciNumber {

    public int fib(int n) {
        if (n < 2) return n;
        int prev = 0, cur = 1;
        for (int i = 2; i <= n; i++) {
            int next = prev + cur;
            prev = cur;
            cur = next;
        }
        return cur;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: n=2
2. example 2: n=4
3. edge: n=0
4. edge: n=1
5. n=10
6. LeetCode max: n=30
7. [perf] n=45 (exponential recursion is too slow)

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-power-of-three/README.md)
