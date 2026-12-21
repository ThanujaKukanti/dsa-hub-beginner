# 23 · Graphs (BFS / DFS) — Concept

A **graph** is a set of **vertices** (nodes) connected by **edges**. Trees are graphs without cycles; grids are graphs where each cell connects to its neighbours. Many "hard-looking" problems become easy once you see the graph.

---

## Vocabulary

```mermaid
graph LR
    A((0)) --- B((1))
    A --- C((2))
    B --- C
    C --- D((3))
    E((4)) --- F((5))
```
- **Undirected** (edges both ways) vs **directed** (`u → v` only).
- **Weighted** (edges have costs) vs **unweighted**.
- **Degree:** number of edges at a node. Directed graphs have an **in-degree** and an **out-degree**.
- **Path**, **cycle**, **connected component** (above: {0,1,2,3} and {4,5}).
- **V** = number of vertices, **E** = number of edges.

## Representations

```
edges: [[0,1],[0,2],[1,2],[2,3]]       (an edge list, how most problems give the input)

adjacency list (use this 95% of the time):   adjacency matrix (dense graphs, small V):
0: [1, 2]                                         0 1 2 3
1: [0, 2]                                      0 [0 1 1 0]
2: [0, 1, 3]                                   1 [1 0 1 0]
3: [2]                                         2 [1 1 0 1]
                                               3 [0 0 1 0]
```

| | Adjacency list | Adjacency matrix |
|---|---|---|
| space | O(V + E) | O(V²) |
| iterate neighbours | O(degree) | O(V) |
| "is u–v an edge?" | O(degree) | O(1) |

### Building an adjacency list in Java

```java
List<List<Integer>> graph = new ArrayList<>();
for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
for (int[] e : edges) {
    graph.get(e[0]).add(e[1]);
    graph.get(e[1]).add(e[0]);      // omit this line for a directed graph
}
```

## The two traversals

### BFS: breadth-first (queue): explores in layers

```java
boolean[] seen = new boolean[n];
Queue<Integer> q = new ArrayDeque<>();
q.offer(start); seen[start] = true;            // mark when ENQUEUED, not when dequeued
while (!q.isEmpty()) {
    int u = q.poll();
    for (int v : graph.get(u)) {
        if (!seen[v]) { seen[v] = true; q.offer(v); }
    }
}
```
```
start 0:  layer 0: {0}   layer 1: {1, 2}   layer 2: {3}
```
**BFS finds shortest paths (fewest edges) in unweighted graphs.**

### DFS: depth-first (recursion or a stack): goes deep first

```java
void dfs(int u, boolean[] seen) {
    seen[u] = true;
    for (int v : graph.get(u)) if (!seen[v]) dfs(v, seen);
}
```
DFS is natural for: reachability, connected components, flood fill, cycle detection, topological sort, backtracking.

**Both are O(V + E):** every node is visited once and every edge is looked at once (twice if undirected).

> The **visited** set is what separates graph traversal from tree traversal. Without it, cycles make you loop forever.

## Grids are graphs

```
grid cell (r, c) → neighbours (r±1, c), (r, c±1)          V = rows × cols, E ≈ 4V
```
Use `int[][] DIRS = {{1,0},{-1,0},{0,1},{0,-1}}`, a bounds check, and either a `visited` array or modify the grid in place (mark visited cells).

## Counting connected components

```java
int components = 0;
for (int i = 0; i < n; i++) {
    if (!seen[i]) { components++; dfs(i, seen); }
}
```

## Degree tricks (no traversal needed)

- **Star graph:** the centre is the node that appears in **every** edge.
- **Town judge:** in a "trust" graph, the judge has in-degree n−1 and out-degree 0 → keep `score = in − out`.

## What's in Level 2 / 3

- **Topological sort** (Kahn's BFS with in-degrees / DFS post-order): course schedules, build orders
- **Shortest paths:** Dijkstra (weighted), 0-1 BFS, Bellman-Ford (with k edges), Floyd-Warshall
- **Minimum spanning tree:** Prim, Kruskal (with union-find)
- **Bipartite check** (2-colouring), cycle detection in directed graphs (3 colours)
- **Bridges / articulation points** (Tarjan), strongly connected components (Level 3)

---

Next: [patterns.md](patterns.md)
