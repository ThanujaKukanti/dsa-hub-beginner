# Binary Search

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#704 Binary Search](https://leetcode.com/problems/binary-search/) &nbsp;·&nbsp; **Topic:** Binary Search

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-search-insert-position/README.md)

## Problem

Given a sorted (ascending) array of **distinct** integers `nums` and a `target`, return the index of `target`, or `-1` if it isn't there. You must write an **O(log n)** algorithm.

**Example 1**
```
Input:  nums = [-1,0,3,5,9,12], target = 9
Output: 4
```

**Example 2**
```
Input:  nums = [-1,0,3,5,9,12], target = 2
Output: -1
```

**Constraints:** `1 <= nums.length <= 10^4`, `-10^4 < nums[i], target < 10^4`, sorted, distinct.

## Your task

1. Open [`BinarySearch.java`](BinarySearch.java) and write your code where it says `TODO`.
2. Run it from this folder: `java BinarySearch.java` (or `./judge.sh BinarySearch` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Compare the target with the middle element. Which half can you throw away?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Closed interval: `lo = 0, hi = n - 1, while (lo <= hi)`, with `mid = lo + (hi - lo) / 2`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Exact-match binary search** (closed interval template).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
lo = 0, hi = n-1
while lo <= hi:
    mid = lo + (hi - lo) / 2
    if nums[mid] == target: return mid
    if nums[mid] < target: lo = mid + 1
    else: hi = mid - 1
return -1
```

**Dry run** target 9 in `[-1,0,3,5,9,12]`: mid=2 (3) < 9 → lo=3; mid=4 (9) → found **4**.

**Why `lo <= hi`?** With `lo == hi` one element is still unchecked. `<` would skip it (e.g. a single-element array).

**Why `lo + (hi - lo) / 2`?** `lo + hi` can exceed `Integer.MAX_VALUE` for huge arrays or value ranges. It's a classic bug: Java's own `Arrays.binarySearch` had it until 2006.

**Complexity:** Time **O(log n)**, Space **O(1)**. The recursive version is O(log n) space.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class BinarySearch {

    public int search(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 8 tests check</b></summary>

1. example 1: target 9
2. example 2: target 2 (absent)
3. first element
4. last element
5. edge: single element hit
6. edge: single element miss
7. smaller than all
8. [perf] 300000 searches in n=2,000,000 (needs O(log n))

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-search-insert-position/README.md)
