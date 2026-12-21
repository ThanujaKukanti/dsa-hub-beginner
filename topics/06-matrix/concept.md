# 06 · Matrix (2-D Arrays) — Concept

A matrix is an array of arrays: `int[][] grid` has `grid.length` rows, and row `r` has `grid[r].length` columns.

```
            col 0  col 1  col 2  col 3
          ┌──────┬──────┬──────┬──────┐
row 0     │  1   │  2   │  3   │  4   │      grid[0][2] = 3
          ├──────┼──────┼──────┼──────┤
row 1     │  5   │  6   │  7   │  8   │      grid[r][c]: row first, then column
          ├──────┼──────┼──────┼──────┤
row 2     │  9   │ 10   │ 11   │ 12   │      rows m = 3, cols n = 4
          └──────┴──────┴──────┴──────┘
```

---

## Basics in Java

```java
int m = grid.length, n = grid[0].length;     // check grid.length > 0 first if it can be empty
int[][] copy = new int[m][n];                 // all zeros
for (int r = 0; r < m; r++)
    for (int c = 0; c < n; c++)
        copy[r][c] = grid[r][c];

System.out.println(Arrays.deepToString(grid)); // print a matrix
```

## Coordinates you'll use all the time

```
main diagonal:       r == c                    ↘
anti-diagonal:       r + c == n - 1            ↙
same "↘" diagonal:   r - c is constant
same "↙" diagonal:   r + c is constant
transpose:           (r, c) → (c, r)
rotate 90° right:    (r, c) → (c, n-1-r)
flatten to 1-D:      index = r * n + c,   r = index / n,   c = index % n
```

## The 4 (or 8) neighbours

```java
int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};     // up, down, left, right
for (int[] d : DIRS) {
    int nr = r + d[0], nc = c + d[1];
    if (nr >= 0 && nr < m && nc >= 0 && nc < n) {   // ALWAYS bounds-check
        // visit grid[nr][nc]
    }
}
```

```
        (r-1,c)
           ↑
(r,c-1) ← (r,c) → (r,c+1)
           ↓
        (r+1,c)
```

## Traversal orders

| Order | How | Used for |
|---|---|---|
| row by row | `for r { for c }` | most problems (cache-friendly) |
| column by column | `for c { for r }` | column checks |
| diagonal | fix `r - c` or `r + c` | Toeplitz, diagonal sums |
| spiral | shrink 4 boundaries | Spiral Matrix (Level 2) |
| from a corner | e.g. top-right "staircase" | search in a sorted matrix |

## Complexity

A full scan of an `m × n` matrix is **O(m·n)**, which is optimal whenever every cell matters. Sorted rows and columns let you do better (staircase: O(m + n), binary search: O(m log n)).

## Basic implementation: transpose and rotate

```java
static int[][] transpose(int[][] a) {           // works for non-square matrices too
    int m = a.length, n = a[0].length;
    int[][] t = new int[n][m];
    for (int r = 0; r < m; r++)
        for (int c = 0; c < n; c++)
            t[c][r] = a[r][c];
    return t;
}

// rotate a square matrix 90° clockwise IN PLACE = transpose + reverse each row
static void rotate(int[][] a) {
    int n = a.length;
    for (int r = 0; r < n; r++)
        for (int c = r + 1; c < n; c++) { int x = a[r][c]; a[r][c] = a[c][r]; a[c][r] = x; }
    for (int[] row : a)
        for (int l = 0, h = n - 1; l < h; l++, h--) { int x = row[l]; row[l] = row[h]; row[h] = x; }
}
```

---

Next: [patterns.md](patterns.md)
