# Maximum Average Subarray I

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#643 Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) &nbsp;·&nbsp; **Topic:** Sliding Window

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-substrings-of-size-three-with-distinct-characters/README.md)

## Problem

Given an integer array `nums` of `n` elements and an integer `k`, find a contiguous subarray of length exactly `k` with the **maximum average**, and return that average. Answers within `10^-5` are accepted.

**Example 1**
```
Input:  nums = [1,12,-5,-6,50,3], k = 4
Output: 12.75      ((12 - 5 - 6 + 50) / 4)
```

**Example 2**
```
Input:  nums = [5], k = 1
Output: 5.0
```

**Constraints:** `1 <= k <= n <= 10^5`, `-10^4 <= nums[i] <= 10^4`

## Your task

1. Open [`MaxAverageSubarrayI.java`](MaxAverageSubarrayI.java) and write your code where it says `TODO`.
2. Run it from this folder: `java MaxAverageSubarrayI.java` (or `./judge.sh MaxAverageSubarrayI` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

All windows have the same length k, so the max average is just the max **sum** divided by k.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Compute the first window's sum, then slide: add the new element, subtract the one that left.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Fixed-size sliding window** with a running sum.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Brute force:** sum every window from scratch → O(n·k), which is 10¹⁰ in the worst case. Too slow.

**Sliding window**
```
sum = nums[0] + ... + nums[k-1]
best = sum
for r in k..n-1:
    sum += nums[r] - nums[r-k]
    best = max(best, sum)
return best / (double) k
```

**Dry run** `[1,12,-5,-6,50,3]`, k=4: sum=2 → +50−1=51 → +3−12=42 → best 51 → **12.75**.

**Complexity:** Time **O(n)**, Space **O(1)**.

**Pitfalls**
- Divide only once at the end, as `double`: `best / (double) k`. Integer division would give 12.
- Start `best` from the first window, not 0: all sums can be negative.
- Overflow? Max |sum| = 10⁵ × 10⁴ = 10⁹, which fits in an int (barely). Use `long` if the constraints were bigger.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class MaxAverageSubarrayI {

    public double findMaxAverage(int[] nums, int k) {
        long sum = 0;
        for (int i = 0; i < k; i++) sum += nums[i];
        long best = sum;
        for (int r = k; r < nums.length; r++) {
            sum += nums[r] - nums[r - k];
            best = Math.max(best, sum);
        }
        return best / (double) k;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [1,12,-5,-6,50,3], k=4
2. example 2: [5], k=1
3. all negative [-3,-1,-2], k=2
4. k = n [4,0,4,1]
5. best window at the end
6. [perf] n=1000000, k=500000 (needs O(n))

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-substrings-of-size-three-with-distinct-characters/README.md)
