# 23 · Graphs — Patterns & Cheat Sheet

**Signals:** "nodes and edges", "connected", "network", "friends / trust / follows", "grid of cells", "islands", "reachable", "shortest number of steps", "prerequisites".

```mermaid
flowchart TD
    A{Graph question} --> B{Only degrees matter?}
    B -->|yes| B1[Count in/out degree<br/>Star Center, Town Judge]
    A --> C{Reachability / regions?}
    C -->|yes| C1[DFS or BFS flood fill<br/>Flood Fill, Islands]
    A --> D{Fewest steps, unweighted?}
    D -->|yes| D1[BFS by layers]
    A --> E{Connectivity queries,<br/>edges added over time?}
    E -->|yes| E1[Union-Find: topic 24]
    A --> F{Ordering with dependencies?}
    F -->|yes| F1[Topological sort: Level 2]
    A --> G{Weighted shortest path?}
    G -->|yes| G1[Dijkstra: Level 2]
```

---

## Pattern 1 · Degree counting

```java
int[] score = new int[n + 1];
for (int[] e : trust) { score[e[0]]--; score[e[1]]++; }   // out-degree −1, in-degree +1
// judge: score == n − 1
```
Problems: *Find Center of Star Graph*, *Find the Town Judge*.

## Pattern 2 · Flood fill (DFS on a grid)

```java
void fill(int[][] g, int r, int c, int from, int to) {
    if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != from) return;
    g[r][c] = to;                                          // marking = visiting
    fill(g, r + 1, c, from, to); fill(g, r - 1, c, from, to);
    fill(g, r, c + 1, from, to); fill(g, r, c - 1, from, to);
}
```
⚠️ If `from == to`, return immediately, or the recursion never ends (nothing gets "marked").
Problems: *Flood Fill*. Level 2: *Number of Islands*, *Max Area of Island*, *Surrounded Regions*.

## Pattern 3 · Count edges of a shape (perimeter)

Each land cell contributes 4 sides, minus 2 for each shared edge with a neighbouring land cell:
```
perimeter = 4 × land − 2 × (adjacent land pairs)
```
Count only the up and left neighbours to avoid double counting.
Problems: *Island Perimeter*.

## Pattern 4 · BFS shortest path (Level 2 ★)

Unweighted edges → BFS layers = distances. Multi-source BFS (start from all sources at once): *Rotting Oranges*, *01 Matrix*.

## Pattern 5 · Connected components

Loop over all nodes; start a DFS/BFS from each unvisited one; count. Or union-find (topic 24).

## Pattern 6 · Topological sort (Level 2 ★)

Kahn's algorithm: repeatedly remove nodes with in-degree 0. If not all nodes get removed, there's a cycle. *Course Schedule I/II*.

## Coming in Level 2 / 3

- Number of Islands ★, Clone Graph ★, Pacific Atlantic Water Flow, Rotting Oranges, Walls and Gates
- Course Schedule I/II ★, Graph Valid Tree, Number of Connected Components
- Network Delay Time (Dijkstra), Cheapest Flights within K Stops, Min Cost to Connect All Points (MST)
- Word Ladder (BFS on an implicit graph), Alien Dictionary (topo sort), Critical Connections (Tarjan), Level 3

## Cheat sheet

```java
// adjacency list
List<List<Integer>> g = new ArrayList<>(); for (...) g.add(new ArrayList<>());
// BFS skeleton
Queue<Integer> q = new ArrayDeque<>(); q.offer(s); seen[s] = true;
while (!q.isEmpty()) { int u = q.poll(); for (int v : g.get(u)) if (!seen[v]) { seen[v] = true; q.offer(v); } }
// grid neighbours
int[][] D = {{1,0},{-1,0},{0,1},{0,-1}};
```

| Need | Use | Time |
|---|---|---|
| reachability / components | DFS or BFS | O(V + E) |
| fewest edges | BFS | O(V + E) |
| weighted shortest path | Dijkstra | O(E log V) |
| dependency order | topological sort | O(V + E) |
| dynamic connectivity | union-find | ~O(α(n)) per op |

**Common bugs:** marking visited when **dequeuing** instead of enqueuing (nodes get queued many times) · forgetting the reverse edge in undirected graphs · deep recursion on huge grids (use BFS or an explicit stack).
