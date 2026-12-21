# 06 · Matrix — Patterns & Cheat Sheet

**Signals:** grid, board, image, 2-D array, "diagonal", "rotate", "rows and columns sorted".

---

## Pattern 1 · Diagonals by index arithmetic

```
  ↘ main: r == c            ↙ anti: c == n-1-r
[ X . . X ]
[ . X X . ]        a cell in the centre of an odd n is on BOTH:
[ . X X . ]        count it only once
[ X . . X ]
```
Problems: *Matrix Diagonal Sum*.

## Pattern 2 · Build a new matrix with swapped coordinates

`result[c][r] = matrix[r][c]`. The result has dimensions **n × m**, not m × n.
Problems: *Transpose Matrix*. Level 2: *Rotate Image* (transpose + reverse rows).

## Pattern 3 · Compare each cell with a neighbour

"All diagonals are constant" ⇔ every cell equals its **top-left neighbour**:
```
[1 2 3 4]
[5 1 2 3]     grid[r][c] == grid[r-1][c-1]  for all r, c >= 1
[9 5 1 2]
```
No need to walk each diagonal separately.
Problems: *Toeplitz Matrix*.

## Pattern 4 · Staircase walk on a sorted matrix

Rows and columns both sorted (descending here). Start at a corner where one move **increases** and the other **decreases** the value. Each step eliminates a whole row or column: **O(m + n)**.

```
 4  3  2 -1        start bottom-left (or top-right)
 3  2  1 -1        if negative → everything to its right in this row is negative too:
 1  1 -1 -2           count (n - c), move up
-1 -1 -2 -3        else move right
```
Problems: *Count Negative Numbers in a Sorted Matrix*. Level 2: *Search a 2D Matrix II*.

## Pattern 5 · Grid as a graph (preview)

Cells are nodes and neighbours are edges. Flood fill, islands and shortest paths in a maze use BFS/DFS: see topic 23 (Graphs).

## Coming in Level 2 / 3

- Spiral Matrix (4 shrinking boundaries), Rotate Image (in place), Set Matrix Zeroes (O(1) space with first row/col as markers)
- Search a 2D Matrix (treat as a sorted 1-D array: `mid → (mid / n, mid % n)`)
- Game of Life (encode old and new state in the same cell)
- 2-D prefix sums, DP on grids (Unique Paths, Minimal Path Sum)

## Cheat sheet

```java
int m = g.length, n = g[0].length;
boolean inBounds = r >= 0 && r < m && c >= 0 && c < n;
int[][] DIRS = {{-1,0},{1,0},{0,-1},{0,1}};
int id = r * n + c;  int rr = id / n, cc = id % n;      // 2-D <-> 1-D
```

**Common bugs:** swapping `m` and `n` in non-square matrices · double-counting the centre of an odd square on both diagonals · forgetting bounds checks before `grid[nr][nc]`.
