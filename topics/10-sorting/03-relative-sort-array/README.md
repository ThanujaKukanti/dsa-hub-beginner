# Relative Sort Array

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1122 Relative Sort Array](https://leetcode.com/problems/relative-sort-array/) &nbsp;·&nbsp; **Topic:** Sorting

[← Previous](../02-height-checker/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-minimum-absolute-difference/README.md)

## Problem

Given two arrays `arr1` and `arr2`, where the elements of `arr2` are **distinct** and every element of `arr2` is also in `arr1`:

Sort `arr1` so that the relative order of its items matches the order in `arr2`. Elements that don't appear in `arr2` go at the **end** in **ascending** order.

**Example 1**
```
Input:  arr1 = [2,3,1,3,2,4,6,7,9,2,19], arr2 = [2,1,4,3,9,6]
Output: [2,2,2,1,4,3,3,9,6,7,19]
```

**Example 2**
```
Input:  arr1 = [28,6,22,8,44,17], arr2 = [22,28,8,6]
Output: [22,28,8,6,17,44]
```

**Constraints:** `1 <= arr1.length, arr2.length <= 1000`, `0 <= arr1[i], arr2[i] <= 1000`

## Your task

1. Open [`RelativeSortArray.java`](RelativeSortArray.java) and write your code where it says `TODO`.
2. Run it from this folder: `java RelativeSortArray.java` (or `./judge.sh RelativeSortArray` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Values are only 0..1000. Count how many times each value appears in arr1.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Output each arr2 value as many times as it was counted (zeroing its count), then sweep 0..1000 for the leftovers in ascending order.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Custom order via counting** (or a rank map + comparator).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: rank comparator**
Map each arr2 value to its index (its rank). Sort boxed `arr1` with a comparator: values with a rank come first, ordered by rank; the others come after, by value. **O(n log n)**.

**Approach 2: counting (O(n + m + k), k = 1001)**
```
count[1001] from arr1
out = [], idx = 0
for v in arr2:              // the required order first
    while count[v]-- > 0: out[idx++] = v
for v in 0..1000:           // leftovers in ascending order
    while count[v]-- > 0: out[idx++] = v
```

**Dry run (example 2)**: counts {28:1, 6:1, 22:1, 8:1, 44:1, 17:1} → arr2 order 22, 28, 8, 6 → leftovers ascending 17, 44.

**Complexity:** Time **O(n + m + k)**, Space **O(k)**.

**When would you pick the comparator?** If values were huge (up to 10⁹), counting by value becomes impossible: use the rank map + sort (or a TreeMap of counts).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class RelativeSortArray {

    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] count = new int[1001];
        for (int v : arr1) count[v]++;
        int[] out = new int[arr1.length];
        int idx = 0;
        for (int v : arr2) {
            while (count[v]-- > 0) out[idx++] = v;
        }
        for (int v = 0; v <= 1000; v++) {
            while (count[v]-- > 0) out[idx++] = v;
        }
        return out;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 4 tests check</b></summary>

1. example 1
2. example 2
3. no leftovers
4. leftovers include 0 and 1000

</details>

---

[← Previous](../02-height-checker/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-minimum-absolute-difference/README.md)
