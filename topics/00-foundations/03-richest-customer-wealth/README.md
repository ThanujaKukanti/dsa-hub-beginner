# Richest Customer Wealth

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1672 Richest Customer Wealth](https://leetcode.com/problems/richest-customer-wealth/) &nbsp;·&nbsp; **Topic:** Foundations: Big-O and the Java Toolkit

[← Previous](../02-number-of-steps-to-reduce-a-number-to-zero/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

You are given an `m x n` integer grid `accounts` where `accounts[i][j]` is the amount of money the `i`-th customer has in the `j`-th bank. A customer's **wealth** is the sum of money in all their bank accounts. Return the wealth of the richest customer.

**Example 1**
```
Input:  accounts = [[1,2,3],[3,2,1]]
Output: 6
```

**Example 2**
```
Input:  accounts = [[1,5],[7,3],[3,5]]
Output: 10
```

**Constraints:** `1 <= m, n <= 50`, `1 <= accounts[i][j] <= 100`

## Your task

1. Open [`RichestCustomerWealth.java`](RichestCustomerWealth.java) and write your code where it says `TODO`.
2. Run it from this folder: `java RichestCustomerWealth.java` (or `./judge.sh RichestCustomerWealth` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Each row is one customer. Sum each row and keep the maximum.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Simulation / 2-D traversal**: nested loops over a matrix with a running maximum.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**

For each row, add its values. Keep `best = max(best, rowSum)`.

```
[1,2,3] → 6   best = 6
[3,2,1] → 6   best = 6
```

**Complexity:** Time **O(m·n)** (every cell is read once, and must be). Space **O(1)**.

**Edge cases:** a single customer; a single bank. Values are positive here; if negatives were allowed, start `best` at `Integer.MIN_VALUE`, not 0.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class RichestCustomerWealth {

    public int maximumWealth(int[][] accounts) {
        int best = 0;
        for (int[] customer : accounts) {
            int sum = 0;
            for (int money : customer) sum += money;
            best = Math.max(best, sum);
        }
        return best;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [[1,2,3],[3,2,1]]
2. example 2: [[1,5],[7,3],[3,5]]
3. [[2,8,7],[7,1,3],[1,9,5]]
4. edge: one customer, one bank
5. richest is the last row
6. max size 50x50 of 100s

</details>

---

[← Previous](../02-number-of-steps-to-reduce-a-number-to-zero/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
