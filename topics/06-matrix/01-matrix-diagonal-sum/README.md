# Matrix Diagonal Sum

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1572 Matrix Diagonal Sum](https://leetcode.com/problems/matrix-diagonal-sum/) &nbsp;·&nbsp; **Topic:** Matrix (2-D Arrays)

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-transpose-matrix/README.md)

## Problem

Given a **square** matrix `mat`, return the sum of its diagonals: all elements on the primary diagonal plus all elements on the secondary diagonal that are **not** on the primary diagonal.

**Example 1**
```
Input:  mat = [[1,2,3],
               [4,5,6],
               [7,8,9]]
Output: 25         (1 + 5 + 9 + 3 + 7; the 5 is counted once)
```

**Example 2**
```
Input:  mat = [[1,1,1,1],
               [1,1,1,1],
               [1,1,1,1],
               [1,1,1,1]]
Output: 8
```

**Example 3**
```
Input:  mat = [[5]]
Output: 5
```

**Constraints:** `1 <= n <= 100`, `1 <= mat[i][j] <= 100`

## Your task

1. Open [`MatrixDiagonalSum.java`](MatrixDiagonalSum.java) and write your code where it says `TODO`.
2. Run it from this folder: `java MatrixDiagonalSum.java` (or `./judge.sh MatrixDiagonalSum` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Row `i` has exactly one primary-diagonal cell `(i, i)` and one secondary-diagonal cell `(i, n-1-i)`. You don't need nested loops.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

When `n` is odd, the centre cell is on both diagonals. Subtract it once.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Diagonals by index arithmetic**, one loop over the rows.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
sum = 0
for i in 0..n-1:
    sum += mat[i][i] + mat[i][n-1-i]
if n is odd: sum -= mat[n/2][n/2]     // centre counted twice
```

**Dry run** 3×3: i=0 → 1+3, i=1 → 5+5, i=2 → 9+7 → 30, minus centre 5 → **25**.

**Complexity:** Time **O(n)** (not O(n²): we touch 2n cells), Space **O(1)**.

**Pitfall:** a nested loop with `if (r == c || r + c == n - 1)` is correct but O(n²). Say why the single loop is better.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class MatrixDiagonalSum {

    public int diagonalSum(int[][] mat) {
        int n = mat.length, sum = 0;
        for (int i = 0; i < n; i++) sum += mat[i][i] + mat[i][n - 1 - i];
        if (n % 2 == 1) sum -= mat[n / 2][n / 2];
        return sum;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: 3x3 (odd, centre once)
2. example 2: 4x4 ones (even)
3. example 3: [[5]]
4. 2x2 [[1,2],[3,4]]
5. max 100x100 of 100s

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-transpose-matrix/README.md)
