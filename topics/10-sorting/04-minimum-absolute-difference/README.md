# Minimum Absolute Difference

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1200 Minimum Absolute Difference](https://leetcode.com/problems/minimum-absolute-difference/) &nbsp;·&nbsp; **Topic:** Sorting

[← Previous](../03-relative-sort-array/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Given an array of **distinct** integers `arr`, find all pairs of elements with the **minimum absolute difference** of any two elements.

Return the pairs `[a, b]` in ascending order (by `a`), where `a < b` and `b - a` equals the minimum difference.

**Example 1**
```
Input:  arr = [4,2,1,3]
Output: [[1,2],[2,3],[3,4]]
```

**Example 2**
```
Input:  arr = [1,3,6,10,15]
Output: [[1,3]]
```

**Example 3**
```
Input:  arr = [3,8,-10,23,19,-4,-14,27]
Output: [[-14,-10],[19,23],[23,27]]
```

**Constraints:** `2 <= arr.length <= 10^5`, `-10^6 <= arr[i] <= 10^6`

## Your task

1. Open [`MinimumAbsoluteDifference.java`](MinimumAbsoluteDifference.java) and write your code where it says `TODO`.
2. Run it from this folder: `java MinimumAbsoluteDifference.java` (or `./judge.sh MinimumAbsoluteDifference` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Checking all pairs is O(n²), too slow. After sorting, where can the closest pair be?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

In a sorted array, the minimum difference is always between **neighbours**. Sort, find the min neighbour gap, then collect the neighbour pairs with that gap.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Sort, then scan adjacent pairs.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Why neighbours?** If `a < b < c` in sorted order, then `c − a = (c − b) + (b − a) > b − a`. A non-adjacent pair can never beat an adjacent pair inside it.

**Algorithm**
```
sort(arr)
minDiff = min over i of arr[i+1] - arr[i]
result = all [arr[i], arr[i+1]] with arr[i+1] - arr[i] == minDiff
```
(One pass also works: if a smaller gap appears, clear the list and restart.)

**Dry run** `[4,2,1,3]` → sorted `[1,2,3,4]` → gaps 1,1,1 → min 1 → `[[1,2],[2,3],[3,4]]`.

**Complexity:** Time **O(n log n)** for sorting (the scan is O(n)), Space **O(1)** extra besides the output.

**Could we beat n log n?** With values in a bounded range of size R, counting sort would make it O(n + R). R = 2·10⁶ here, which is fine, but the sort-based answer is what's expected.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class MinimumAbsoluteDifference {

    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        int[] a = arr.clone();
        Arrays.sort(a);
        int minDiff = Integer.MAX_VALUE;
        for (int i = 0; i + 1 < a.length; i++) minDiff = Math.min(minDiff, a[i + 1] - a[i]);
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i + 1 < a.length; i++) {
            if (a[i + 1] - a[i] == minDiff) res.add(Arrays.asList(a[i], a[i + 1]));
        }
        return res;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [4,2,1,3]
2. example 2: [1,3,6,10,15]
3. example 3: negatives
4. edge: two elements
5. [perf] n=400000 (checking all pairs is too slow)

</details>

---

[← Previous](../03-relative-sort-array/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
