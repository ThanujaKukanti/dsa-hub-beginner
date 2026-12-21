# Find Center of Star Graph

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1791 Find Center of Star Graph](https://leetcode.com/problems/find-center-of-star-graph/) &nbsp;·&nbsp; **Topic:** Graphs (BFS / DFS)

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-find-the-town-judge/README.md)

## Problem

An undirected **star graph** has `n` nodes labelled `1..n`: one **centre** node is connected to every other node, and there are no other edges (so there are exactly `n - 1` edges). Given `edges`, return the centre.

**Example 1**
```
Input:  edges = [[1,2],[2,3],[4,2]]
Output: 2
```

**Example 2**
```
Input:  edges = [[1,2],[5,1],[1,3],[1,4]]
Output: 1
```

**Constraints:** `3 <= n <= 10^5`, `edges.length == n - 1`, valid star graph.

## Your task

1. Open [`CenterOfStarGraph.java`](CenterOfStarGraph.java) and write your code where it says `TODO`.
2. Run it from this folder: `java CenterOfStarGraph.java` (or `./judge.sh CenterOfStarGraph` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

The centre appears in **every** edge. How many edges do you actually need to look at?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Two. The centre is the node shared by the first two edges.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Degree counting**, reduced to an O(1) observation.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**General approach (degree counting):** count each node's degree; the centre has degree n − 1. O(n) time and space.

**O(1) observation:** every edge contains the centre, so the centre is the only node common to `edges[0]` and `edges[1]`:
```
a, b = edges[0]
return (a == edges[1][0] or a == edges[1][1]) ? a : b
```

**Complexity:** **O(1)** time and space.

**Interview lesson:** check what the structure **guarantees** before writing a general algorithm. But mention the degree approach too: it works even if the input might not be a valid star (then verify degree == n − 1).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class CenterOfStarGraph {

    public int findCenter(int[][] edges) {
        int a = edges[0][0], b = edges[0][1];
        return (a == edges[1][0] || a == edges[1][1]) ? a : b;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1
2. example 2
3. centre second in both edges
4. centre first then second
5. n = 100000

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-find-the-town-judge/README.md)
