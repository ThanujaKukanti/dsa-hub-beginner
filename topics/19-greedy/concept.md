# 19 · Greedy — Concept

A **greedy algorithm** builds the answer step by step, always taking the choice that looks **best right now**, and never reconsidering.

It's fast and simple, **but only correct when you can prove the local choice is safe**. That proof is what interviewers ask for.

---

## Greedy vs other strategies

| Strategy | Explores | Typical complexity | Correct when |
|---|---|---|---|
| brute force | every possibility | exponential | always |
| dynamic programming | every *distinct subproblem* | polynomial | optimal substructure + overlapping subproblems |
| **greedy** | **one path** | O(n) or O(n log n) | the greedy choice is always part of some optimal answer |

## Why greedy can fail: coin change

Coins `{1, 3, 4}`, amount 6:
```
greedy: take the largest coin each time → 4 + 1 + 1 = 3 coins
optimal:                                   3 + 3     = 2 coins   ✗ greedy is wrong
```
With coins `{1, 5, 10, 25}` greedy happens to be optimal. Whether it works depends on the input structure, so you need an argument, not a hunch. (Coin change in general is DP: Level 2.)

## How to justify a greedy choice

1. **Exchange argument:** take any optimal solution. If it doesn't use the greedy choice, swap something to make it use it without making it worse. So some optimal solution uses the greedy choice.
2. **"Stays ahead":** after every step, greedy's partial answer is at least as good as any other's.
3. **Small counterexample search:** try tiny inputs (2–4 elements). If greedy fails, you'll usually find out fast.

### Example: Assign Cookies
Children have greed `g[i]`; cookies have size `s[j]`. A child is content if they get a cookie `≥ g[i]`.

Greedy: sort both; give each child (from least greedy) the **smallest cookie that satisfies them**.
Exchange argument: if an optimal answer gives a bigger cookie to that child, swapping in the smallest sufficient cookie frees the bigger one for someone else. It's never worse.

## The common shape of greedy code

```java
Arrays.sort(items, byTheRightKey);     // 1. sorting is usually step one
for (Item it : items) {                // 2. one pass
    if (canTake(it)) take(it);         // 3. local decision, never undone
}
```

Typical keys: sort by **end time** (intervals), by **ratio/value** (units per box), by **size** (cookies), or no sort at all for scan-and-decide problems (lemonade change, flowers).

## Basic implementation: activity selection

The classic greedy proof problem: maximise the number of non-overlapping meetings.
```java
static int maxMeetings(int[][] meetings) {             // meetings[i] = {start, end}
    Arrays.sort(meetings, (a, b) -> Integer.compare(a[1], b[1]));   // earliest END first
    int count = 0, lastEnd = Integer.MIN_VALUE;
    for (int[] m : meetings) {
        if (m[0] >= lastEnd) { count++; lastEnd = m[1]; }
    }
    return count;
}
```
Why end time? The meeting that ends first leaves the most room for the rest (exchange argument). Sorting by start time or by length fails on simple counterexamples. Try to find them!

---

Next: [patterns.md](patterns.md)
