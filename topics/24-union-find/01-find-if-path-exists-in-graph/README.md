# Find if Path Exists in Graph

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1971 Find if Path Exists in Graph](https://leetcode.com/problems/find-if-path-exists-in-graph/) &nbsp;·&nbsp; **Topic:** Union-Find (Disjoint Set Union)

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

There's a **bi-directional** graph with `n` vertices labelled `0..n-1`. The edges are given as `edges[i] = [u, v]`. No pair of vertices has more than one edge, and no vertex has an edge to itself.

Return `true` if there's a valid path from `source` to `destination`.

**Example 1**
```
Input:  n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
Output: true
```

**Example 2**
```
Input:  n = 6, edges = [[0,1],[0,2],[3,5],[5,4],[4,3]], source = 0, destination = 5
Output: false      (0,1,2 and 3,4,5 are separate components)
```

**Constraints:** `1 <= n <= 2 * 10^5`, `0 <= edges.length <= 2 * 10^5`

*Solve it twice: once with BFS/DFS (topic 23) and once with Union-Find (this topic).*

## Your task

1. Open [`FindIfPathExists.java`](FindIfPathExists.java) and write your code where it says `TODO`.
2. Run it from this folder: `java FindIfPathExists.java` (or `./judge.sh FindIfPathExists` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

BFS/DFS: build an adjacency list, start from `source`, and see whether you reach `destination`.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Union-Find: union the endpoints of every edge, then check `find(source) == find(destination)`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Connectivity query**: Union-Find (or BFS/DFS).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: BFS**
```
build an adjacency list
queue = [source], seen = {source}
while queue: u = poll(); if u == destination: return true
             for v in adj[u]: if v not seen: seen.add(v); queue.offer(v)
return false
```
O(V + E) time and space. With n = 2·10⁵, a **recursive** DFS may overflow the default stack, so prefer BFS or an explicit stack.

**Approach 2: Union-Find (shown)**
```
parent[i] = i
for [u, v] in edges: union(u, v)
return find(source) == find(destination)
```
With path compression (+ union by size), each operation is ~O(1) amortised → O(V + E·α(V)) total, O(V) space (no adjacency list needed).

**Which one in an interview?** Both are fine for a single query. Union-Find shines if the question turns into "edges keep arriving, answer connectivity after each one", where BFS would have to start over every time.

**Edge cases:** `source == destination` → true even with no edges; no edges at all.

**Complexity:** **O(V + E·α(V))** time, **O(V)** space.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class FindIfPathExists {

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        int[] parent = new int[n];
        int[] size = new int[n];
        for (int i = 0; i < n; i++) { parent[i] = i; size[i] = 1; }
        for (int[] e : edges) {
            int a = find(parent, e[0]), b = find(parent, e[1]);
            if (a == b) continue;
            if (size[a] < size[b]) { int t = a; a = b; b = t; }
            parent[b] = a;
            size[a] += size[b];
        }
        return find(parent, source) == find(parent, destination);
    }

    private static int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: triangle
2. example 2: two components
3. source == destination, no edges
4. no edges, different nodes
5. long path through many nodes
6. [perf] chain of 200000 nodes
7. [perf] chain broken in the middle

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
