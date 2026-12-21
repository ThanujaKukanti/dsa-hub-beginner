# Find Pivot Index

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#724 Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) &nbsp;·&nbsp; **Topic:** Prefix Sum

[← Previous](../02-find-the-highest-altitude/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-range-sum-query-immutable/README.md)

## Problem

Given an integer array `nums`, return the **pivot index**: the index where the sum of all numbers strictly to its left equals the sum of all numbers strictly to its right. If the index is at the edge, the missing side counts as `0`. Return the **leftmost** pivot index, or `-1` if none exists.

**Example 1**
```
Input:  nums = [1,7,3,6,5,6]
Output: 3          (left: 1+7+3 = 11, right: 5+6 = 11)
```

**Example 2**
```
Input:  nums = [1,2,3]
Output: -1
```

**Example 3**
```
Input:  nums = [2,1,-1]
Output: 0          (left: 0, right: 1 + (-1) = 0)
```

**Constraints:** `1 <= nums.length <= 10^4`, `-1000 <= nums[i] <= 1000`

## Your task

1. Open [`FindPivotIndex.java`](FindPivotIndex.java) and write your code where it says `TODO`.
2. Run it from this folder: `java FindPivotIndex.java` (or `./judge.sh FindPivotIndex` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

If you know the total sum and the sum to the left of i, you can compute the sum to the right without another loop.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

`right = total - left - nums[i]`. Check `left == right`, then add `nums[i]` to `left`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Prefix sum: left sum vs right sum** using the total.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Brute force:** for each i, sum the left and the right separately → O(n²).

**One pass after computing the total**
```
total = sum(nums)
left = 0
for i in 0..n-1:
    right = total - left - nums[i]
    if left == right: return i
    left += nums[i]
return -1
```

**Dry run** `[1,7,3,6,5,6]`, total 28

| i | left | nums[i] | right | match? |
|---|---|---|---|---|
| 0 | 0 | 1 | 27 | |
| 1 | 1 | 7 | 20 | |
| 2 | 8 | 3 | 17 | |
| 3 | 11 | 6 | 11 | ✅ → 3 |

**Complexity:** Time **O(n)** (two passes), Space **O(1)**.

**Edge cases:** index 0 can be the pivot (left sum = 0); negative numbers are fine (no monotonicity is needed, unlike a sliding window). Return the **first** match.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class FindPivotIndex {

    public int pivotIndex(int[] nums) {
        int total = 0;
        for (int x : nums) total += x;
        int left = 0;
        for (int i = 0; i < nums.length; i++) {
            if (left == total - left - nums[i]) return i;
            left += nums[i];
        }
        return -1;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: [1,7,3,6,5,6]
2. example 2: [1,2,3]
3. example 3: pivot at 0 [2,1,-1]
4. pivot at the end [-1,1,5]
5. edge: single element
6. leftmost of several [0,0,0]
7. [perf] n=1000001, pivot is the last index (needs O(n))

</details>

---

[← Previous](../02-find-the-highest-altitude/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-range-sum-query-immutable/README.md)
