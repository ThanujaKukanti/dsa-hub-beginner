# Toeplitz Matrix

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#766 Toeplitz Matrix](https://leetcode.com/problems/toeplitz-matrix/) &nbsp;·&nbsp; **Topic:** Matrix (2-D Arrays)

[← Previous](../02-transpose-matrix/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-count-negative-numbers-in-a-sorted-matrix/README.md)

## Problem

Given an `m x n` matrix, return `true` if it is **Toeplitz**: every diagonal running from top-left to bottom-right has all equal elements.

**Example 1**
```
Input:  [[1,2,3,4],
         [5,1,2,3],
         [9,5,1,2]]
Output: true
Diagonals: [9], [5,5], [1,1,1], [2,2,2], [3,3], [4]
```

**Example 2**
```
Input:  [[1,2],
         [2,2]]
Output: false      (diagonal [1,2] isn't constant)
```

**Constraints:** `1 <= m, n <= 20`

**Follow-up:** what if the matrix is on disk and you can only load **one row** at a time into memory?

## Your task

1. Open [`ToeplitzMatrix.java`](ToeplitzMatrix.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ToeplitzMatrix.java` (or `./judge.sh ToeplitzMatrix` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

You don't need to walk diagonals. Compare each cell with exactly one other cell.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Each cell (r ≥ 1, c ≥ 1) must equal its top-left neighbour `(r-1, c-1)`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Compare each cell with a neighbour** (local check ⇒ global property).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Key insight:** a diagonal is constant ⇔ every adjacent pair on it is equal. The pairs are exactly (cell, its top-left neighbour). So:
```
for r in 1..m-1:
    for c in 1..n-1:
        if matrix[r][c] != matrix[r-1][c-1]: return false
return true
```

**Complexity:** Time **O(m·n)**, Space **O(1)**.

**Follow-up answers**
- *One row at a time:* the check above only ever needs the previous row, so keep just one previous row (O(n) memory): row r is valid if `row[c] == prev[c-1]` for c ≥ 1.
- *Only part of a row fits:* split each row into chunks and compare overlapping chunks. This is the kind of discussion SDE-2 interviews like.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ToeplitzMatrix {

    public boolean isToeplitzMatrix(int[][] matrix) {
        for (int r = 1; r < matrix.length; r++) {
            for (int c = 1; c < matrix[0].length; c++) {
                if (matrix[r][c] != matrix[r - 1][c - 1]) return false;
            }
        }
        return true;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: 3x4 Toeplitz
2. example 2: [[1,2],[2,2]]
3. edge: single row
4. edge: single column
5. breaks in the last cell

</details>

---

[← Previous](../02-transpose-matrix/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-count-negative-numbers-in-a-sorted-matrix/README.md)
