# 24 · Union-Find — Patterns & Cheat Sheet

**Signals:** "connected", "same group", "friends of friends", "number of components / provinces", "does adding this edge create a cycle", "merge accounts", edges given as a list.

---

## Pattern 1 · Connectivity query

Union every edge, then compare roots.
```
edges [[0,1],[1,2],[3,5],[5,4],[4,3]]
groups after unions: {0,1,2}  {3,4,5}
connected(0, 5)? find(0) != find(5) → false
```
Problems: *Find if Path Exists in Graph*.

## Pattern 2 · Count components

Start with `components = n`; each **successful** union decrements it.
Problems (Level 2): *Number of Provinces*, *Number of Connected Components in an Undirected Graph*, *Graph Valid Tree* (exactly n−1 edges and 1 component).

## Pattern 3 · Cycle detection while adding edges

If `union(a, b)` finds both already have the same root, this edge closes a cycle.
Problems (Level 2): *Redundant Connection*.

## Pattern 4 · Group by equivalence

Map each item (email, string, cell) to an integer id, union equivalent items, then collect members by root.
Problems (Level 2): *Accounts Merge*, *Similar String Groups*, *Most Stones Removed*.

## Pattern 5 · Kruskal's MST (Level 2/3)

Sort edges by weight; add an edge iff `union` succeeds. Problems: *Min Cost to Connect All Points*.

## Template

```java
int[] parent = new int[n];
for (int i = 0; i < n; i++) parent[i] = i;

int find(int x) { while (parent[x] != x) { parent[x] = parent[parent[x]]; x = parent[x]; } return x; }
boolean union(int a, int b) { int ra = find(a), rb = find(b); if (ra == rb) return false; parent[ra] = rb; return true; }
```
(Add union by size when n is large or the interviewer asks about complexity.)

## Coming in Level 2 / 3

- Number of Provinces, Redundant Connection, Graph Valid Tree, Accounts Merge
- Number of Islands II (online), Satisfiability of Equality Equations, Evaluate Division (weighted DSU)
- Swim in Rising Water, Bricks Falling When Hit (reverse time), Level 3

**Common bugs:** `parent[a] = b` instead of `parent[find(a)] = find(b)` (linking non-roots breaks groups) · forgetting path compression (O(n) chains) · comparing `parent[a] == parent[b]` instead of `find(a) == find(b)`.
