# Transpose Matrix

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#867 Transpose Matrix](https://leetcode.com/problems/transpose-matrix/) &nbsp;·&nbsp; **Topic:** Matrix (2-D Arrays)

[← Previous](../01-matrix-diagonal-sum/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-toeplitz-matrix/README.md)

## Problem

Given a 2-D integer array `matrix` (not necessarily square), return its **transpose**: the matrix flipped over its main diagonal, so rows become columns.

**Example 1**
```
Input:  [[1,2,3],
         [4,5,6],
         [7,8,9]]
Output: [[1,4,7],
         [2,5,8],
         [3,6,9]]
```

**Example 2**
```
Input:  [[1,2,3],
         [4,5,6]]          (2 x 3)
Output: [[1,4],
         [2,5],
         [3,6]]            (3 x 2)
```

**Constraints:** `1 <= m, n <= 1000`, `1 <= m * n <= 10^5`

## Your task

1. Open [`TransposeMatrix.java`](TransposeMatrix.java) and write your code where it says `TODO`.
2. Run it from this folder: `java TransposeMatrix.java` (or `./judge.sh TransposeMatrix` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

If the input is m × n, the output is n × m. Where does `matrix[r][c]` go?

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Build a new matrix with swapped coordinates**: `t[c][r] = matrix[r][c]`.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
t = new int[n][m]
for r in 0..m-1:
    for c in 0..n-1:
        t[c][r] = matrix[r][c]
```

**Why not in place?** In-place swapping `a[r][c] ↔ a[c][r]` only works for **square** matrices (the shape changes otherwise). For square ones, loop only over `c > r` (the upper triangle), or you'd swap every pair twice and end where you started.

**Complexity:** Time **O(m·n)**, Space **O(m·n)** for the output.

**Pitfall:** `new int[m][n]` (same shape) → ArrayIndexOutOfBounds for non-square input.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class TransposeMatrix {

    public int[][] transpose(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int[][] t = new int[n][m];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) t[c][r] = matrix[r][c];
        }
        return t;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 4 tests check</b></summary>

1. example 1: 3x3
2. example 2: 2x3 -> 3x2
3. single row -> column
4. edge: 1x1

</details>

---

[← Previous](../01-matrix-diagonal-sum/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-toeplitz-matrix/README.md)
