# Min Cost Climbing Stairs

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#746 Min Cost Climbing Stairs](https://leetcode.com/problems/min-cost-climbing-stairs/) &nbsp;·&nbsp; **Topic:** Dynamic Programming (1-D)

[← Previous](../02-climbing-stairs/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-pascals-triangle/README.md)

## Problem

`cost[i]` is the cost of stepping **on** step `i`. Once you pay it, you can climb one or two steps. You can start on step `0` or step `1`. Return the minimum cost to reach the **top**, which is the position just past the last step (index `n`).

**Example 1**
```
Input:  cost = [10,15,20]
Output: 15         (start on step 1, pay 15, jump 2 to the top)
```

**Example 2**
```
Input:  cost = [1,100,1,1,1,100,1,1,100,1]
Output: 6          (step on indices 0, 2, 4, 6, 7, 9)
```

**Constraints:** `2 <= cost.length <= 1000`, `0 <= cost[i] <= 999`

## Your task

1. Open [`MinCostClimbingStairs.java`](MinCostClimbingStairs.java) and write your code where it says `TODO`.
2. Run it from this folder: `java MinCostClimbingStairs.java` (or `./judge.sh MinCostClimbingStairs` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Let `dp[i]` = the minimum total cost to **stand on** step i (including paying cost[i]). Where could you have come from?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

`dp[i] = cost[i] + min(dp[i-1], dp[i-2])`. The top can be reached from either of the last two steps: `min(dp[n-1], dp[n-2])`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**"Last move" for minimum cost** (1-D DP, rolling variables).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**State:** `dp[i]` = minimum total cost to stand on step i (cost[i] included).

**Recurrence:** you arrived from i−1 or i−2, so
```
dp[i] = cost[i] + min(dp[i-1], dp[i-2])
dp[0] = cost[0], dp[1] = cost[1]           (you can start on either for free)
answer = min(dp[n-1], dp[n-2])            (jump from either to the top)
```

**Dry run** `[10,15,20]`: dp = [10, 15, 20 + min(15,10) = 30] → answer min(30, 15) = **15**.

**Space optimisation:** only the last two dp values are needed:
```
a = cost[0], b = cost[1]
for i in 2..n-1: (a, b) = (b, cost[i] + min(a, b))
return min(a, b)
```

**Complexity:** Time **O(n)**, Space **O(1)**.

**Alternative state (equally valid):** `dp[i]` = min cost to **reach** position i (cost not yet paid) → `dp[i] = min(dp[i-1] + cost[i-1], dp[i-2] + cost[i-2])`, answer `dp[n]`. Different definitions, same answer. Always say which one you're using.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class MinCostClimbingStairs {

    public int minCostClimbingStairs(int[] cost) {
        int a = cost[0], b = cost[1];
        for (int i = 2; i < cost.length; i++) {
            int c = cost[i] + Math.min(a, b);
            a = b;
            b = c;
        }
        return Math.min(a, b);
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [10,15,20]
2. example 2
3. two steps: [5,3]
4. all zero
5. [0,2,2,1]

</details>

---

[← Previous](../02-climbing-stairs/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-pascals-triangle/README.md)
