# Island Perimeter

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#463 Island Perimeter](https://leetcode.com/problems/island-perimeter/) &nbsp;·&nbsp; **Topic:** Graphs (BFS / DFS)

[← Previous](../03-flood-fill/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

You're given a `row x col` grid where `1` is land and `0` is water. Cells connect horizontally and vertically. The grid is surrounded by water and contains **exactly one island** (no lakes inside it). Each cell is a 1×1 square. Return the island's **perimeter**.

**Example 1**
```
Input:  grid = [[0,1,0,0],
                [1,1,1,0],
                [0,1,0,0],
                [1,1,0,0]]
Output: 16
```

**Example 2**
```
Input:  grid = [[1]]
Output: 4
```

**Example 3**
```
Input:  grid = [[1,0]]
Output: 4
```

**Constraints:** `1 <= row, col <= 100`

## Your task

1. Open [`IslandPerimeter.java`](IslandPerimeter.java) and write your code where it says `TODO`.
2. Run it from this folder: `java IslandPerimeter.java` (or `./judge.sh IslandPerimeter` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Each land cell has 4 sides. A side counts toward the perimeter only if it faces water or the border.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Count: 4 per land cell, minus 2 for every pair of adjacent land cells (check only up and left so each pair is counted once).

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Count edges of a shape** (no traversal needed).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: count exposed sides**
For each land cell, add 1 for each of its 4 neighbours that is water or outside the grid.

**Approach 2: 4·land − 2·shared (shown)**
```
for each land cell:
    perimeter += 4
    if the cell above is land: perimeter -= 2      // the shared edge hides one side of each cell
    if the cell to the left is land: perimeter -= 2
```
Checking only up and left counts each adjacent pair exactly once.

**Dry run (example 1):** 7 land cells → 28. Shared pairs: (0,1)-(1,1), (1,0)-(1,1), (1,1)-(1,2), (1,1)-(2,1), (2,1)-(3,1), (3,0)-(3,1) = 6 → 28 − 12 = **16** ✓.

**Complexity:** Time **O(rows·cols)**, Space **O(1)**.

**Alternative:** a DFS from any land cell, adding 1 every time it steps into water or off the grid. Same complexity, more code. Good to know, since it's the way to go when the shape is found by traversal anyway.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class IslandPerimeter {

    public int islandPerimeter(int[][] grid) {
        int perimeter = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] != 1) continue;
                perimeter += 4;
                if (r > 0 && grid[r - 1][c] == 1) perimeter -= 2;
                if (c > 0 && grid[r][c - 1] == 1) perimeter -= 2;
            }
        }
        return perimeter;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1
2. example 2: [[1]]
3. example 3: [[1,0]]
4. 2x2 block
5. horizontal bar of 3
6. 100x100 all land

</details>

---

[← Previous](../03-flood-fill/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
