# Move Zeroes

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#283 Move Zeroes](https://leetcode.com/problems/move-zeroes/) &nbsp;·&nbsp; **Topic:** Two Pointers

[← Previous](../03-squares-of-a-sorted-array/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-merge-sorted-array/README.md)

## Problem

Given an integer array `nums`, move all `0`s to the end while keeping the **relative order** of the non-zero elements. Do it **in place**, without copying the array.

**Example 1**
```
Input:  nums = [0,1,0,3,12]
Output: [1,3,12,0,0]
```

**Example 2**
```
Input:  nums = [0]
Output: [0]
```

**Constraints:** `1 <= nums.length <= 10^4`, `-2^31 <= nums[i] <= 2^31 - 1`

**Follow-up:** minimise the total number of operations.

## Your task

1. Open [`MoveZeroes.java`](MoveZeroes.java) and write your code where it says `TODO`.
2. Run it from this folder: `java MoveZeroes.java` (or `./judge.sh MoveZeroes` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Use one pointer to read every element and another to remember where the next non-zero should go.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

After all non-zeros are moved forward, fill the rest with zeros. Or swap as you go, to do it in a single pass.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Reader / writer pointers** (stable in-place compaction).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Version A: copy then fill**
```
w = 0
for r in 0..n-1: if nums[r] != 0: nums[w++] = nums[r]
while w < n: nums[w++] = 0
```

**Version B: swap (fewer writes when there are few zeros)**
```
w = 0
for r in 0..n-1:
    if nums[r] != 0: swap(nums[w], nums[r]); w++
```
Invariant: `nums[0..w-1]` holds the non-zeros in original order, and `nums[w..r-1]` holds only zeros.

**Dry run (B)** `[0,1,0,3,12]`

| r | nums[r] | action | array | w |
|---|---|---|---|---|
| 0 | 0 | - | [0,1,0,3,12] | 0 |
| 1 | 1 | swap(0,1) | [1,0,0,3,12] | 1 |
| 2 | 0 | - | same | 1 |
| 3 | 3 | swap(1,3) | [1,3,0,0,12] | 2 |
| 4 | 12 | swap(2,4) | [1,3,12,0,0] | 3 |

**Complexity:** Time **O(n)**, Space **O(1)**.

**Follow-up answer:** version B writes only when needed. If the array has no zeros, both pointers stay equal and every swap is with itself (you can add `if (w != r)` to skip those).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class MoveZeroes {

    public void moveZeroes(int[] nums) {
        int w = 0;
        for (int r = 0; r < nums.length; r++) {
            if (nums[r] != 0) {
                int t = nums[w];
                nums[w] = nums[r];
                nums[r] = t;
                w++;
            }
        }
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [0,1,0,3,12]
2. example 2: [0]
3. no zeros [4,2,7]
4. all zeros [0,0,0]
5. negatives keep order [0,-1,0,-2]
6. [perf] n=200000 half zeros (needs O(n))

</details>

---

[← Previous](../03-squares-of-a-sorted-array/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-merge-sorted-array/README.md)
