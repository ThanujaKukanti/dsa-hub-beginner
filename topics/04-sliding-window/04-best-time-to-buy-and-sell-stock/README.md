# Best Time to Buy and Sell Stock

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#121 Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) &nbsp;·&nbsp; **Topic:** Sliding Window

[← Previous](../03-contains-duplicate-ii/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

`prices[i]` is a stock's price on day `i`. Choose **one** day to buy and a **later** day to sell. Return the maximum profit, or `0` if no profit is possible.

**Example 1**
```
Input:  prices = [7,1,5,3,6,4]
Output: 5          (buy at 1 on day 1, sell at 6 on day 4)
```

**Example 2**
```
Input:  prices = [7,6,4,3,1]
Output: 0          (prices only fall)
```

**Constraints:** `1 <= prices.length <= 10^5`, `0 <= prices[i] <= 10^4`

## Your task

1. Open [`BestTimeToBuySellStock.java`](BestTimeToBuySellStock.java) and write your code where it says `TODO`.
2. Run it from this folder: `java BestTimeToBuySellStock.java` (or `./judge.sh BestTimeToBuySellStock` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

If you sell today, which buy day is best? The cheapest day **before** today.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Keep the minimum price seen so far, and compute `today - minSoFar` every day.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Growing window with a running minimum** (also called "Kadane-style" one pass).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Brute force:** every pair (buy i < sell j) → O(n²) = 5·10⁹ for n = 10⁵. Too slow.

**One pass**

Fix the **sell** day. The best buy day for it is the minimum price among the earlier days. So keep `minPrice` as you go:
```
minPrice = +∞, best = 0
for p in prices:
    minPrice = min(minPrice, p)
    best = max(best, p - minPrice)
```

**Dry run** `[7,1,5,3,6,4]`

| p | minPrice | p − min | best |
|---|---|---|---|
| 7 | 7 | 0 | 0 |
| 1 | 1 | 0 | 0 |
| 5 | 1 | 4 | 4 |
| 3 | 1 | 2 | 4 |
| 6 | 1 | 5 | **5** |
| 4 | 1 | 3 | 5 |

**Complexity:** Time **O(n)**, Space **O(1)**.

**Two-pointer view (same algorithm):** `l` = buy day, `r` = sell day. If `prices[r] < prices[l]`, move `l = r` (found a cheaper buy). Otherwise update the profit.

**Family (Levels 2–3):** II (unlimited trades, add every rise), with cooldown, with fee, at most 2 / k trades. All solved by a "state machine" DP.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class BestTimeToBuySellStock {

    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE, best = 0;
        for (int p : prices) {
            minPrice = Math.min(minPrice, p);
            best = Math.max(best, p - minPrice);
        }
        return best;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: [7,1,5,3,6,4]
2. example 2: falling [7,6,4,3,1]
3. edge: single day
4. min after max [2,4,1]
5. new min later wins [3,8,1,9]
6. zero prices [0,0,0]
7. [perf] n=1000000 (needs O(n))

</details>

---

[← Previous](../03-contains-duplicate-ii/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
