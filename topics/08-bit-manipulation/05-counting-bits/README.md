# Counting Bits

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#338 Counting Bits](https://leetcode.com/problems/counting-bits/) &nbsp;·&nbsp; **Topic:** Bit Manipulation

[← Previous](../04-missing-number/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-reverse-bits/README.md)

## Problem

Given an integer `n`, return an array `ans` of length `n + 1` such that `ans[i]` is the number of 1s in the binary representation of `i`, for every `0 <= i <= n`.

**Example 1**
```
Input:  n = 2
Output: [0,1,1]        (0 → 0, 1 → 1, 2 → 10)
```

**Example 2**
```
Input:  n = 5
Output: [0,1,1,2,1,2]  (3 → 11, 4 → 100, 5 → 101)
```

**Constraints:** `0 <= n <= 10^5`

**Follow-up:** popcount for each number is O(n log n). Can you do it in **O(n)**, in one pass, without built-ins?

## Your task

1. Open [`CountingBits.java`](CountingBits.java) and write your code where it says `TODO`.
2. Run it from this folder: `java CountingBits.java` (or `./judge.sh CountingBits` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

How are the bits of `i` related to the bits of `i / 2` (that is, `i >> 1`)?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

`i` has the same bits as `i >> 1`, plus its lowest bit: `ans[i] = ans[i >> 1] + (i & 1)`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**DP on bits**: reuse the answer for a smaller number.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Naive:** popcount each i separately → O(n log n) (or O(n·32)).

**DP (O(n))**

Shifting right drops the last bit, so `i` and `i >> 1` share every bit except the last one:
```
i = 13 = 1101,  i >> 1 = 6 = 110  → bits(13) = bits(6) + 1
i = 12 = 1100,  i >> 1 = 6 = 110  → bits(12) = bits(6) + 0
```
Since `i >> 1 < i`, its answer is already computed:
```
ans[0] = 0
for i in 1..n: ans[i] = ans[i >> 1] + (i & 1)
```

**Alternative DP:** `ans[i] = ans[i & (i - 1)] + 1` (remove the lowest set bit, add one).

**Complexity:** Time **O(n)**, Space **O(1)** extra (the output is required).

This is your first **dynamic programming** problem: a table where each entry is built from earlier entries. More in topic 25.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class CountingBits {

    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        for (int i = 1; i <= n; i++) ans[i] = ans[i >> 1] + (i & 1);
        return ans;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: n=2
2. example 2: n=5
3. edge: n=0
4. n=8
5. [perf] n=100000

</details>

---

[← Previous](../04-missing-number/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-reverse-bits/README.md)
