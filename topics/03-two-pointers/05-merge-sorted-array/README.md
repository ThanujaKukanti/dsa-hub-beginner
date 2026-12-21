# Merge Sorted Array

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#88 Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) &nbsp;·&nbsp; **Topic:** Two Pointers

[← Previous](../04-move-zeroes/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-is-subsequence/README.md)

## Problem

You are given two integer arrays `nums1` and `nums2`, sorted in non-decreasing order, and two integers `m` and `n`: the number of real elements in each. `nums1` has length `m + n`; its last `n` slots are `0` placeholders.

Merge `nums2` into `nums1` so that `nums1` becomes one sorted array. Do it in place (return nothing).

**Example 1**
```
Input:  nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
Output: [1,2,2,3,5,6]
```

**Example 2**
```
Input:  nums1 = [1], m = 1, nums2 = [], n = 0
Output: [1]
```

**Example 3**
```
Input:  nums1 = [0], m = 0, nums2 = [1], n = 1
Output: [1]
```

**Constraints:** `0 <= m, n <= 200`, `1 <= m + n <= 200`, `-10^9 <= values <= 10^9`

**Follow-up:** O(m + n) time.

## Your task

1. Open [`MergeSortedArray.java`](MergeSortedArray.java) and write your code where it says `TODO`.
2. Run it from this folder: `java MergeSortedArray.java` (or `./judge.sh MergeSortedArray` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Merging from the front would overwrite `nums1` elements you haven't read yet. Where is the free space?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Merge from the **back**: compare the largest remaining elements and write the bigger one at position `k = m + n - 1`, moving backwards.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Merge with two pointers, from the back** (so writes never overwrite unread data).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Naive:** copy `nums2` into the tail and sort → O((m+n) log(m+n)).

**Optimal: three pointers from the back**
```
i = m-1 (last real in nums1), j = n-1 (last in nums2), k = m+n-1 (write position)
while j >= 0:
    if i >= 0 and nums1[i] > nums2[j]: nums1[k--] = nums1[i--]
    else:                              nums1[k--] = nums2[j--]
```
The loop runs **while nums2 has elements**. If nums1's elements run out first, the rest of nums2 is copied. If nums2 runs out first, nums1's remaining prefix is already in place.

**Dry run**
```
nums1 = [1,2,3,_,_,_]  nums2 = [2,5,6]
3 vs 6 → put 6 at 5    [1,2,3,_,_,6]
3 vs 5 → put 5 at 4    [1,2,3,_,5,6]
3 vs 2 → put 3 at 3    [1,2,3,3,5,6]   (i moves)
2 vs 2 → put 2 (nums2) [1,2,2,3,5,6]
j < 0 → done
```

**Complexity:** Time **O(m + n)**, Space **O(1)**.

**Why from the back is safe:** the write index `k = i + j + 1` is always ≥ `i`, so we never overwrite an unread `nums1` element.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class MergeSortedArray {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1, j = n - 1, k = m + n - 1;
        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) nums1[k--] = nums1[i--];
            else nums1[k--] = nums2[j--];
        }
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1
2. example 2: nums2 empty
3. example 3: nums1 empty (m=0)
4. all of nums2 smaller
5. negatives and duplicates

</details>

---

[← Previous](../04-move-zeroes/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-is-subsequence/README.md)
