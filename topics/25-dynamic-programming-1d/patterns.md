# 25 · Dynamic Programming (1-D) — Patterns & Cheat Sheet

**Signals:** "number of ways", "minimum cost", "maximum profit/sum", "can you reach", choices at each step whose effects add up, and a brute force that recomputes the same thing.

```mermaid
flowchart TD
    A{DP?} --> B[Count ways:<br/>sum over the last move]
    A --> C[Min/Max cost:<br/>best over the last move]
    A --> D[Build each row<br/>from the previous row]
    B --> B1[Climbing Stairs, Tribonacci]
    C --> C1[Min Cost Climbing Stairs<br/>Level 2: House Robber, Coin Change]
    D --> D1[Pascal's Triangle<br/>Level 2: grid DP]
```

---

## Pattern 1 · Linear recurrence over the last k states

```
T(n) = T(n-1) + T(n-2) + T(n-3)
keep 3 rolling variables → O(n) time, O(1) space
```
Problems: *N-th Tribonacci Number*, *Climbing Stairs*.

## Pattern 2 · "Last move" for counting ways

Ask: **what was the last step?** Sum over all possibilities.
```
ways(i) = ways(i-1) + ways(i-2)        (last step was 1 or 2)
```

## Pattern 3 · "Last move" for min/max cost

```
dp[i] = cost[i] + min(dp[i-1], dp[i-2])   (cost to stand on step i)
answer = min(dp[n-1], dp[n-2])            (the top is one past the last step)
```
Problems: *Min Cost Climbing Stairs*. Level 2: *House Robber* (`dp[i] = max(dp[i-1], dp[i-2] + nums[i])`).

## Pattern 4 · Row from the previous row

```
row 0:        1
row 1:       1 1
row 2:      1 2 1
row 3:     1 3 3 1           row[j] = prev[j-1] + prev[j]
```
Problems: *Pascal's Triangle*. This is 2-D DP in disguise, the gateway to grid problems (Level 2: *Unique Paths*).

## The DP interview script

1. Brute-force recursion → state the exponential complexity.
2. Point out the overlapping subproblems → add a memo → O(states).
3. Convert to bottom-up → explain the order.
4. Optimise space (rolling variables) → explain why it's safe.

## Coming in Level 2 / 3

| Level 2 (1-D and 2-D) | Level 3 |
|---|---|
| House Robber I/II, Decode Ways, Coin Change, Word Break | Burst Balloons (interval DP) |
| Longest Increasing Subsequence, Partition Equal Subset Sum (0/1 knapsack) | Regular Expression / Wildcard Matching |
| Unique Paths, Longest Common Subsequence, Edit Distance | Bitmask DP (shortest path visiting all nodes) |
| Best Time to Buy/Sell with Cooldown (state machine) | DP on trees (Binary Tree Cameras), digit DP |
| Maximum Product Subarray, Palindromic Substrings | Distinct Subsequences, Edit Distance variants |

## Cheat sheet

```java
// counting / min-cost over the previous two states, O(1) space
int prev2 = base0, prev1 = base1;
for (int i = 2; i <= n; i++) {
    int cur = combine(prev1, prev2);   // + for ways, Math.min(...) + cost for min-cost
    prev2 = prev1;
    prev1 = cur;
}
return prev1;
```

**Common bugs:** wrong base cases (dp[0] for "ways to stand at the ground" is 1, not 0) · off-by-one between "step index" and "number of steps" · overflow in counting problems (use long or the given modulo) · optimising space before the recurrence is correct.
