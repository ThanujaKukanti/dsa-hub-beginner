# Missing Number

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#268 Missing Number](https://leetcode.com/problems/missing-number/) &nbsp;·&nbsp; **Topic:** Bit Manipulation

[← Previous](../03-single-number/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-counting-bits/README.md)

## Problem

Given an array `nums` containing `n` **distinct** numbers in the range `[0, n]`, return the only number in that range that is missing.

**Example 1**
```
Input:  nums = [3,0,1]
Output: 2
```

**Example 2**
```
Input:  nums = [0,1]
Output: 2
```

**Example 3**
```
Input:  nums = [9,6,4,2,3,5,7,0,1]
Output: 8
```

**Constraints:** `n == nums.length`, `1 <= n <= 10^4`, all numbers distinct.

**Follow-up:** O(1) extra space and O(n) time.

## Your task

1. Open [`MissingNumber.java`](MissingNumber.java) and write your code where it says `TODO`.
2. Run it from this folder: `java MissingNumber.java` (or `./judge.sh MissingNumber` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

You know exactly which numbers *should* be there: 0, 1, …, n. Compare what should be with what is.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Either sum: `n(n+1)/2 − sum(nums)`, or XOR all indices 0..n with all values: the pairs cancel.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**XOR indices with values** (or the Gauss sum formula).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approaches**

| Approach | Time | Space |
|---|---|---|
| sort, find the gap | O(n log n) | O(1) |
| HashSet of values, check 0..n | O(n) | O(n) |
| **Gauss sum** `n(n+1)/2 − Σnums` | O(n) | O(1) |
| **XOR** | O(n) | O(1) |

**XOR version**
```
x = n                       // the index n has no array slot, so start with it
for i in 0..n-1: x ^= i ^ nums[i]
return x
```
Every number that is present appears once as an index and once as a value, so it cancels; the missing one appears only once.

**Dry run** `[3,0,1]`, n=3: x = 3 ^ (0^3) ^ (1^0) ^ (2^1) = 2 ✓.

**Sum version note:** `n(n+1)/2` can overflow for big n (not here, since n ≤ 10⁴). The XOR version never overflows, which is a nice point to raise.

**Complexity:** Time **O(n)**, Space **O(1)**.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class MissingNumber {

    public int missingNumber(int[] nums) {
        int x = nums.length;
        for (int i = 0; i < nums.length; i++) x ^= i ^ nums[i];
        return x;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [3,0,1]
2. example 2: missing n [0,1]
3. example 3
4. missing 0: [1]
5. missing 1: [0]
6. [perf] n=1000000 (needs O(n))

</details>

---

[← Previous](../03-single-number/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-counting-bits/README.md)
