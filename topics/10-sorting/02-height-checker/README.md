# Height Checker

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1051 Height Checker](https://leetcode.com/problems/height-checker/) &nbsp;·&nbsp; **Topic:** Sorting

[← Previous](../01-sort-array-by-parity/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-relative-sort-array/README.md)

## Problem

Students should stand in **non-decreasing** order of height. You're given `heights`, the current order. Return the number of indices where `heights[i]` differs from the height that **should** be there in sorted order.

**Example 1**
```
Input:  heights = [1,1,4,2,1,3]
Output: 3
expected = [1,1,1,2,3,4] → indices 2, 4, 5 differ
```

**Example 2**
```
Input:  heights = [5,1,2,3,4]
Output: 5
```

**Example 3**
```
Input:  heights = [1,2,3,4,5]
Output: 0
```

**Constraints:** `1 <= heights.length <= 100`, `1 <= heights[i] <= 100`

## Your task

1. Open [`HeightChecker.java`](HeightChecker.java) and write your code where it says `TODO`.
2. Run it from this folder: `java HeightChecker.java` (or `./judge.sh HeightChecker` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Build the expected order (a sorted copy) and compare position by position.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Heights are only 1..100, so counting sort gives the expected order in O(n + 100).

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Sort a copy and compare positions**, with counting sort for small values.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1:** `expected = heights.clone(); Arrays.sort(expected);` then count mismatches → **O(n log n)**.

**Approach 2: counting sort (O(n + k), k = 100)**
```
count[101]
for h in heights: count[h]++
idx = 0, mismatches = 0
for h in 1..100:
    repeat count[h] times:
        if heights[idx] != h: mismatches++
        idx++
```
We never even build the sorted array: we walk the counts and compare on the fly.

**Dry run** `[1,1,4,2,1,3]`: counts 1:3, 2:1, 3:1, 4:1 → expected 1,1,1,2,3,4 → mismatches at index 2 (4 vs 1), 4 (1 vs 3), 5 (3 vs 4) → **3**.

**Complexity:** Time **O(n + k)**, Space **O(k)**.

**Trap:** sorting `heights` itself (instead of a copy) destroys the original order you need to compare against.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class HeightChecker {

    public int heightChecker(int[] heights) {
        int[] count = new int[101];
        for (int h : heights) count[h]++;
        int idx = 0, mismatches = 0;
        for (int h = 1; h <= 100; h++) {
            while (count[h]-- > 0) {
                if (heights[idx] != h) mismatches++;
                idx++;
            }
        }
        return mismatches;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [1,1,4,2,1,3]
2. example 2: [5,1,2,3,4]
3. example 3: already sorted
4. edge: single
5. all equal
6. reverse [3,2,1]

</details>

---

[← Previous](../01-sort-array-by-parity/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-relative-sort-array/README.md)
