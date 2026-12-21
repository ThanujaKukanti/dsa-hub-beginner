# Flood Fill

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#733 Flood Fill](https://leetcode.com/problems/flood-fill/) &nbsp;·&nbsp; **Topic:** Graphs (BFS / DFS)

[← Previous](../02-find-the-town-judge/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-island-perimeter/README.md)

## Problem

An image is an `m x n` grid of integers (pixel colours). Starting from pixel `(sr, sc)`, perform a **flood fill**: recolour the starting pixel, and every pixel connected to it **4-directionally** with the **same original colour**, to `color`. Return the modified image.

**Example 1**
```
Input:  image = [[1,1,1],
                 [1,1,0],
                 [1,0,1]], sr = 1, sc = 1, color = 2
Output: [[2,2,2],
         [2,2,0],
         [2,0,1]]
The bottom-right 1 isn't connected (only diagonally) → unchanged.
```

**Example 2**
```
Input:  image = [[0,0,0],[0,0,0]], sr = 0, sc = 0, color = 0
Output: [[0,0,0],[0,0,0]]      (already that colour)
```

**Constraints:** `1 <= m, n <= 50`, `0 <= colours < 2^16`

## Your task

1. Open [`FloodFill.java`](FloodFill.java) and write your code where it says `TODO`.
2. Run it from this folder: `java FloodFill.java` (or `./judge.sh FloodFill` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

DFS (or BFS) from the start pixel: recolour it, then visit its 4 neighbours that still have the original colour.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Careful: if the new colour equals the original colour, recolouring doesn't "mark" anything, and the recursion loops forever. Return early.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Flood fill: DFS on a grid**, where recolouring doubles as the visited marker.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**DFS**
```
orig = image[sr][sc]
if orig == color: return image                  // nothing to do (and avoids infinite recursion)
fill(r, c):
    if out of bounds or image[r][c] != orig: return
    image[r][c] = color                         // visit + mark
    fill(r+1, c); fill(r-1, c); fill(r, c+1); fill(r, c-1)
```

**Why the early return matters:** we use "pixel still has `orig`" as "not visited yet". If `orig == color`, a recoloured pixel still looks unvisited → infinite recursion → StackOverflowError. (Example 2 checks it.)

**BFS version:** a queue of cells; same checks; avoids deep recursion on big images.

**Complexity:** Time **O(m·n)** (each pixel recoloured at most once), Space **O(m·n)** worst case for the recursion or queue.

**This exact pattern** solves *Number of Islands* (count how many flood fills you start), *Max Area of Island*, and *Surrounded Regions* (Level 2).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class FloodFill {

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int orig = image[sr][sc];
        if (orig != color) fill(image, sr, sc, orig, color);
        return image;
    }

    private void fill(int[][] img, int r, int c, int orig, int color) {
        if (r < 0 || c < 0 || r >= img.length || c >= img[0].length || img[r][c] != orig) return;
        img[r][c] = color;
        fill(img, r + 1, c, orig, color);
        fill(img, r - 1, c, orig, color);
        fill(img, r, c + 1, orig, color);
        fill(img, r, c - 1, orig, color);
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1
2. example 2: same colour (no infinite loop)
3. single pixel
4. diagonals don't connect
5. 50x50 all zeros -> 7

</details>

---

[← Previous](../02-find-the-town-judge/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-island-perimeter/README.md)
