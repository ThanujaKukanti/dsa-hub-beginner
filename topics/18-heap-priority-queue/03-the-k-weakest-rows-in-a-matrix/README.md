# The K Weakest Rows in a Matrix

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1337 The K Weakest Rows in a Matrix](https://leetcode.com/problems/the-k-weakest-rows-in-a-matrix/) &nbsp;·&nbsp; **Topic:** Heap / Priority Queue

[← Previous](../02-kth-largest-element-in-a-stream/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-relative-ranks/README.md)

## Problem

You're given an `m x n` binary matrix `mat` of soldiers (`1`) and civilians (`0`). In each row, all soldiers stand **in front of** (to the left of) all civilians.

Row `i` is **weaker** than row `j` if it has fewer soldiers, or the same number of soldiers and `i < j`. Return the indices of the `k` weakest rows, from weakest to strongest.

**Example 1**
```
Input:  mat = [[1,1,0,0,0],
               [1,1,1,1,0],
               [1,0,0,0,0],
               [1,1,0,0,0],
               [1,1,1,1,1]], k = 3
Output: [2,0,3]
soldiers per row: 2, 4, 1, 2, 5 → weakest: row 2 (1), row 0 (2), row 3 (2)
```

**Example 2**
```
Input:  mat = [[1,0,0,0],[1,1,1,1],[1,0,0,0],[1,0,0,0]], k = 2
Output: [0,2]
```

**Constraints:** `2 <= m, n <= 100`, `1 <= k <= m`

## Your task

1. Open [`KWeakestRows.java`](KWeakestRows.java) and write your code where it says `TODO`.
2. Run it from this folder: `java KWeakestRows.java` (or `./judge.sh KWeakestRows` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Count the soldiers in each row. Since soldiers come first, you can binary-search the first 0.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Rank rows by (soldiers, index). A max-heap of size k keeps the k weakest; or simply sort the pairs.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Heap with a custom comparator** (+ binary search per row).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Step 1: count soldiers per row.** Rows look like `1 1 1 0 0`, so the count = index of the first 0 → binary search: **O(log n)** per row (or O(n) by scanning).

**Step 2: pick the k weakest by (count, index).**

*Option A: sort* all `{count, index}` pairs → O(m log m).

*Option B: max-heap of size k* (keeps the k weakest; the root is the strongest among them):
```
pq = max-heap by (count desc, index desc)
for each row: offer {count, i}; if size > k: poll
pop everything into the answer from the back (the heap pops strongest first)
```
→ O(m log k).

**Complexity:** **O(m log n + m log k)** time, **O(k)** space.

**Tie-break detail:** equal soldier counts → smaller index is weaker. Getting the comparator right on both keys is what this problem tests.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class KWeakestRows {

    public int[] kWeakestRows(int[][] mat, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) ->
                a[0] != b[0] ? Integer.compare(b[0], a[0]) : Integer.compare(b[1], a[1]));   // strongest on top
        for (int i = 0; i < mat.length; i++) {
            heap.offer(new int[]{soldiers(mat[i]), i});
            if (heap.size() > k) heap.poll();
        }
        int[] ans = new int[k];
        for (int j = k - 1; j >= 0; j--) ans[j] = heap.poll()[1];
        return ans;
    }

    // index of the first 0 = number of soldiers (binary search)
    private static int soldiers(int[] row) {
        int lo = 0, hi = row.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (row[mid] == 0) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: k=3
2. example 2: k=2
3. k = m returns all rows ranked
4. all rows equal: by index
5. rows of zeros

</details>

---

[← Previous](../02-kth-largest-element-in-a-stream/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-relative-ranks/README.md)
