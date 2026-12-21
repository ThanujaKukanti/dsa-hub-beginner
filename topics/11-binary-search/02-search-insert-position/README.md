# Search Insert Position

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#35 Search Insert Position](https://leetcode.com/problems/search-insert-position/) &nbsp;·&nbsp; **Topic:** Binary Search

[← Previous](../01-binary-search/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-find-smallest-letter-greater-than-target/README.md)

## Problem

Given a sorted array of distinct integers and a `target`, return the index if the target is found. If not, return the index where it **would be inserted** to keep the array sorted. O(log n) required.

**Example 1**
```
Input:  nums = [1,3,5,6], target = 5
Output: 2
```

**Example 2**
```
Input:  nums = [1,3,5,6], target = 2
Output: 1
```

**Example 3**
```
Input:  nums = [1,3,5,6], target = 7
Output: 4
```

**Constraints:** `1 <= nums.length <= 10^4`, `-10^4 <= nums[i], target <= 10^4`, sorted, distinct.

## Your task

1. Open [`SearchInsertPosition.java`](SearchInsertPosition.java) and write your code where it says `TODO`.
2. Run it from this folder: `java SearchInsertPosition.java` (or `./judge.sh SearchInsertPosition` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Both cases ask the same question: what's the first index whose value is **≥ target**?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Half-open template: `lo = 0, hi = n` (n is a valid answer!), `while (lo < hi)`: if `nums[mid] >= target` then `hi = mid` else `lo = mid + 1`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Lower bound**: first index with `nums[i] >= target`.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Reframe:** "found" and "insert position" are both **the first index i with nums[i] ≥ target**.
```
nums = [1, 3, 5, 6]
target 5:  F  F  T  T  → 2
target 2:  F  T  T  T  → 1
target 7:  F  F  F  F  → 4 (= n, past the end)
```

**Algorithm (half-open)**
```
lo = 0, hi = n          // the answer can be n
while lo < hi:
    mid = (lo + hi) >>> 1
    if nums[mid] >= target: hi = mid
    else: lo = mid + 1
return lo
```

**Alternative:** the closed-interval exact search, returning `lo` at the end. After the loop, `lo` is exactly the insertion point.

**Complexity:** Time **O(log n)**, Space **O(1)**.

**This is `Arrays.binarySearch`'s insertion point** and C++'s `lower_bound`, one of the most reused snippets in interviews.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class SearchInsertPosition {

    public int searchInsert(int[] nums, int target) {
        int lo = 0, hi = nums.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (nums[mid] >= target) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: found 5
2. example 2: insert 2
3. example 3: insert at end 7
4. insert at start 0
5. edge: single [1], target 1
6. edge: single [1], target 2
7. negatives

</details>

---

[← Previous](../01-binary-search/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-find-smallest-letter-greater-than-target/README.md)
