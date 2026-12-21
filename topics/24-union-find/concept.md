# 24 · Union-Find (Disjoint Set Union) — Concept

**Union-Find** (also called **DSU**) keeps track of elements partitioned into **groups** (connected components). It supports two operations, both in nearly **O(1)**:

- `find(x)`: which group is x in? (returns the group's **representative**, or "root")
- `union(a, b)`: merge the groups of a and b

Perfect for "are these connected?" questions when edges arrive one by one.

---

## The idea: a forest of parent pointers

Each element points to a parent; a root points to itself. Two elements are in the same group iff they have the same root.

```
parent = [0, 0, 1, 3, 3]        meaning: 1→0, 2→1, 4→3

    0         3
    |         |
    1         4
    |
    2

find(2) = 0, find(4) = 3 → different groups
union(2, 4): attach root 3 under root 0 →      0
                                             /   \
                                            1     3
                                            |     |
                                            2     4
```

## Two optimisations that make it fast

**1. Path compression:** after finding the root, point every node on the path **directly** at the root.
```
before find(4):  4 → 3 → 1 → 0           after:  4 → 0, 3 → 0, 1 → 0
```

**2. Union by rank/size:** attach the **smaller** tree under the larger one, so trees stay shallow.

With both, a sequence of operations costs **O(α(n))** each. α is the inverse Ackermann function, which is ≤ 4 for any n you'll ever see, so effectively constant.

## Basic implementation (memorise this)

```java
class DSU {
    private final int[] parent, size;
    private int components;

    DSU(int n) {
        parent = new int[n];
        size = new int[n];
        components = n;
        for (int i = 0; i < n; i++) { parent[i] = i; size[i] = 1; }
    }

    int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];   // path compression (halving): point to the grandparent
            x = parent[x];
        }
        return x;
    }

    boolean union(int a, int b) {            // returns false if already connected
        int ra = find(a), rb = find(b);
        if (ra == rb) return false;
        if (size[ra] < size[rb]) { int t = ra; ra = rb; rb = t; }
        parent[rb] = ra;                      // smaller tree under the bigger one
        size[ra] += size[rb];
        components--;
        return true;
    }

    boolean connected(int a, int b) { return find(a) == find(b); }
    int components() { return components; }
}
```
A recursive `find` with full compression is also common: `return parent[x] == x ? x : (parent[x] = find(parent[x]));`

## Union-Find vs BFS/DFS

| | BFS / DFS | Union-Find |
|---|---|---|
| one connectivity question on a fixed graph | ✅ O(V + E) | ✅ O(E·α) |
| edges arrive one at a time, query after each | ❌ re-traverse each time | ✅ near O(1) per edge |
| detect a cycle while adding undirected edges | possible | ✅ `union` returns false → cycle |
| shortest path / distances | ✅ BFS | ❌ no distances |
| removing edges | ✅ | ❌ (DSU can't split groups) |

## Typical uses

- Number of connected components / provinces
- Detect the redundant edge that creates a cycle (*Redundant Connection*)
- Kruskal's minimum spanning tree (Level 2/3)
- Grouping equivalent items (*Accounts Merge*, *Similar String Groups*)
- Grid connectivity: map cell `(r, c)` → id `r * cols + c`

---

Next: [patterns.md](patterns.md)
