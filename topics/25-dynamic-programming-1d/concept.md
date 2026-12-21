# 25 · Dynamic Programming (1-D) — Concept

**Dynamic programming (DP)** = solve a problem by combining answers to **smaller subproblems**, computing each subproblem **once** and storing it.

DP applies when a problem has:
1. **Optimal substructure:** the answer for n is built from answers for smaller inputs.
2. **Overlapping subproblems:** the same smaller inputs are needed again and again.

You already met it: *Fibonacci with memo* (topic 09) and *Counting Bits* (topic 08).

---

## From recursion to DP: Climbing Stairs

"You can climb 1 or 2 steps. How many ways to reach step n?"

The last move was either a 1-step (from n−1) or a 2-step (from n−2):
```
ways(n) = ways(n − 1) + ways(n − 2)        ways(0) = 1, ways(1) = 1
```

**1. Plain recursion: O(2ⁿ)** (the same values recomputed over and over)
```
                ways(5)
             /          \
        ways(4)        ways(3)        ← ways(3) computed twice, ways(2) three times...
        /     \        /     \
   ways(3)  ways(2) ways(2) ways(1)
```

**2. Top-down (memoisation): O(n)**
```java
int[] memo = new int[n + 1];               // 0 = not computed yet
int ways(int n) {
    if (n <= 1) return 1;
    if (memo[n] != 0) return memo[n];
    return memo[n] = ways(n - 1) + ways(n - 2);
}
```

**3. Bottom-up (tabulation): O(n)**: fill a table from the smallest subproblem upward
```java
int[] dp = new int[n + 1];
dp[0] = 1; dp[1] = 1;
for (int i = 2; i <= n; i++) dp[i] = dp[i - 1] + dp[i - 2];
return dp[n];
```
```
i:   0  1  2  3  4  5
dp:  1  1  2  3  5  8
```

**4. Space-optimised: O(1)**: each value only needs the previous two
```java
int a = 1, b = 1;                           // dp[i-2], dp[i-1]
for (int i = 2; i <= n; i++) { int c = a + b; a = b; b = c; }
return b;
```

## The DP recipe (use it every time)

```mermaid
flowchart LR
    A[1 Define the state<br/>dp i means ...] --> B[2 Recurrence<br/>dp i from smaller states]
    B --> C[3 Base cases]
    C --> D[4 Order of computation<br/>so dependencies are ready]
    D --> E[5 Answer location<br/>dp n, max of dp, ...]
    E --> F[6 Optimise space<br/>if only a few previous states are used]
```

**Step 1 is the hard part.** Write it as a sentence: "`dp[i]` = the minimum cost to reach step i". If you can't say it in words, you're not ready to code.

## Top-down vs bottom-up

| | Top-down (memo) | Bottom-up (table) |
|---|---|---|
| how | recursion + cache | loops filling an array |
| pros | natural to write from the recurrence; only computes needed states | no recursion depth limit; easy space optimisation |
| cons | stack depth; overhead of calls | must figure out the fill order |
| interview tip | fine to start here | convert to this when asked to optimise |

## Recognising 1-D DP

| Signal | Typical state |
|---|---|
| "number of ways to reach n" | `dp[i]` = ways to reach i |
| "minimum cost / maximum value up to i" | `dp[i]` = best answer for the prefix ending at i |
| each step depends on a fixed number of previous steps | rolling variables |
| building rows from previous rows (Pascal) | `row[j] = prev[j-1] + prev[j]` |

## Complexity

**Time = number of states × work per state.** Space = number of states (often reducible).
Climbing stairs: n states × O(1) → O(n) time, O(1) space after optimisation.

---

Next: [patterns.md](patterns.md)
