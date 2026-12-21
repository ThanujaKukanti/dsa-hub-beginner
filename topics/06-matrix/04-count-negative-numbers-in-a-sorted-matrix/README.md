# Count Negative Numbers in a Sorted Matrix

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1351 Count Negative Numbers in a Sorted Matrix](https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/) &nbsp;·&nbsp; **Topic:** Matrix (2-D Arrays)

[← Previous](../03-toeplitz-matrix/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Given an `m x n` matrix `grid` sorted in **non-increasing** order both row-wise and column-wise, return the number of **negative** numbers in it.

**Example 1**
```
Input:  [[ 4, 3, 2,-1],
         [ 3, 2, 1,-1],
         [ 1, 1,-1,-2],
         [-1,-1,-2,-3]]
Output: 8
```

**Example 2**
```
Input:  [[3,2],[1,0]]
Output: 0
```

**Constraints:** `1 <= m, n <= 100`, `-100 <= grid[i][j] <= 100`

**Follow-up:** can you do it in O(m + n)?

## Your task

1. Open [`CountNegativesSortedMatrix.java`](CountNegativesSortedMatrix.java) and write your code where it says `TODO`.
2. Run it from this folder: `java CountNegativesSortedMatrix.java` (or `./judge.sh CountNegativesSortedMatrix` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

In each row, once a value is negative, everything to its right is negative too. And the boundary only moves **left** as you go down.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Start at the bottom-left corner. Negative → the rest of this row is negative: add `n - c` and move **up**. Otherwise move **right**.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Staircase walk on a sorted matrix**: each step discards a whole row or column.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approaches**

| Approach | Time |
|---|---|
| check every cell | O(m·n) |
| binary search the first negative in each row | O(m log n) |
| **staircase from the bottom-left** | **O(m + n)** |

**Staircase**
```
r = m-1, c = 0, count = 0
while r >= 0 and c < n:
    if grid[r][c] < 0:
        count += n - c      // this cell and everything right of it
        r--                 // row done
    else:
        c++                 // this column is non-negative from here up
return count
```

**Dry run** (example 1): start (3,0) = −1 → +4, up → (2,0)=1 → right → (2,1)=1 → right → (2,2)=−1 → +2, up → (1,2)=1 → right → (1,3)=−1 → +1, up → (0,3)=−1 → +1 → total **8**.

**Why it works:** columns are sorted too, so the first negative column of row r−1 is at or **right** of row r's. The pointer only moves up or right, at most m + n moves.

**Complexity:** Time **O(m + n)**, Space **O(1)**.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class CountNegativesSortedMatrix {

    public int countNegatives(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int r = m - 1, c = 0, count = 0;
        while (r >= 0 && c < n) {
            if (grid[r][c] < 0) {
                count += n - c;
                r--;
            } else {
                c++;
            }
        }
        return count;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: 4x4
2. example 2: no negatives
3. all negative 2x3
4. edge: 1x1 negative
5. single row [5,1,0,-1]
6. single column

</details>

---

[← Previous](../03-toeplitz-matrix/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
