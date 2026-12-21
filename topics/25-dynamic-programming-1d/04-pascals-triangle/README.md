# Pascal's Triangle

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#118 Pascal's Triangle](https://leetcode.com/problems/pascals-triangle/) &nbsp;·&nbsp; **Topic:** Dynamic Programming (1-D)

[← Previous](../03-min-cost-climbing-stairs/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Given an integer `numRows`, return the first `numRows` rows of **Pascal's triangle**. Each number is the sum of the two numbers directly above it; the edges are 1.

```
        1
       1 1
      1 2 1
     1 3 3 1
    1 4 6 4 1
```

**Example 1**
```
Input:  numRows = 5
Output: [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
```

**Example 2**
```
Input:  numRows = 1
Output: [[1]]
```

**Constraints:** `1 <= numRows <= 30`

## Your task

1. Open [`PascalsTriangle.java`](PascalsTriangle.java) and write your code where it says `TODO`.
2. Run it from this folder: `java PascalsTriangle.java` (or `./judge.sh PascalsTriangle` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Row i has i + 1 numbers. Its first and last numbers are 1.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

For the inner positions: `row[j] = prev[j-1] + prev[j]`, where `prev` is the row above.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Build each row from the previous row** (2-D DP table, one row at a time).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
triangle = []
for i in 0..numRows-1:
    row = [1] * (i + 1)
    for j in 1..i-1:
        row[j] = triangle[i-1][j-1] + triangle[i-1][j]
    triangle.add(row)
```

**Dry run (row 3 from row 2 = [1,2,1]):** [1, 1+2, 2+1, 1] = **[1,3,3,1]**.

**DP view:** `C(i, j) = C(i−1, j−1) + C(i−1, j)`. Each entry is the binomial coefficient "i choose j", the number of paths from the top to that cell. That's the same idea as *Unique Paths* on a grid (Level 2).

**Complexity:** Time **O(numRows²)**: the output itself has ~n²/2 numbers, so you can't do better. Space O(1) beyond the output.

**Follow-up (LeetCode 119, Pascal's Triangle II):** return only row k using **O(k) space**. Update a single array **from right to left**: `row[j] += row[j-1]` (going right-to-left keeps `row[j-1]` from being overwritten before it's used).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class PascalsTriangle {

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) row.add(1);
                else row.add(triangle.get(i - 1).get(j - 1) + triangle.get(i - 1).get(j));
            }
            triangle.add(row);
        }
        return triangle;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: 5 rows
2. example 2: 1 row
3. 2 rows
4. 30 rows: middle of the last row
5. 30 rows: count

</details>

---

[← Previous](../03-min-cost-climbing-stairs/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
