# 16 · Binary Tree — Patterns & Cheat Sheet

**Signals:** `TreeNode`, root, depth, height, level, path, subtree, symmetric, ancestor.

```mermaid
flowchart TD
    A{Tree problem} --> B{Answer depends on<br/>children's answers?}
    B -->|yes| B1[Post-order: compute left and right,<br/>then combine. Height, balanced, diameter]
    A --> C{Need info from<br/>the root downward?}
    C -->|yes| C1[Pass parameters down:<br/>remaining sum, current path]
    A --> D{Level by level?}
    D -->|yes| D1[BFS with a queue]
    A --> E{Compare two trees<br/>or two halves?}
    E -->|yes| E1[Recurse on pairs of nodes]
```

---

## Pattern 1 · Traversal orders

| Order | Use |
|---|---|
| pre-order | copy, serialize, "process the parent before the children", paths from the root |
| in-order | BST → sorted values |
| post-order | heights, sizes, anything that needs both children's results first |
| level-order (BFS) | per-level answers, minimum depth, right side view |

Problems: *Binary Tree Inorder Traversal* (recursive + iterative).

## Pattern 2 · Bottom-up: return a value from each subtree

```java
int height(TreeNode n) {
    if (n == null) return 0;
    return 1 + Math.max(height(n.left), height(n.right));
}
```
Problems: *Maximum Depth*, *Balanced Binary Tree*.

## Pattern 3 · Bottom-up with a global answer

The function **returns** one thing (the height) but **updates** another (the best path through this node).
```
diameter through node = height(left) + height(right)        (edges)
return to parent       = 1 + max(height(left), height(right))
```
Problems: *Diameter of Binary Tree*. Level 3: *Binary Tree Maximum Path Sum*.

## Pattern 4 · Top-down: pass state to children

```java
boolean hasPathSum(TreeNode n, int remaining) {
    if (n == null) return false;
    remaining -= n.val;
    if (n.left == null && n.right == null) return remaining == 0;   // check at LEAVES only
    return hasPathSum(n.left, remaining) || hasPathSum(n.right, remaining);
}
```
Problems: *Path Sum*, *Binary Tree Paths* (topic 21).

## Pattern 5 · Two trees (or mirror halves) in lockstep

```java
boolean same(TreeNode a, TreeNode b) {
    if (a == null || b == null) return a == b;      // both null → true, one null → false
    return a.val == b.val && same(a.left, b.left) && same(a.right, b.right);
}
// mirror: compare a.left with b.right and a.right with b.left
```
Problems: *Same Tree*, *Symmetric Tree*, *Subtree of Another Tree*.

## Pattern 6 · Modify the tree recursively

```java
TreeNode invert(TreeNode n) {
    if (n == null) return null;
    TreeNode l = invert(n.left), r = invert(n.right);
    n.left = r; n.right = l;
    return n;
}
```
Problems: *Invert Binary Tree*.

## Avoid this classic trap: O(n²) by recomputing heights

```java
// ❌ calls height() at every node → O(n²) on a skewed tree
isBalanced(n) = |height(l) - height(r)| <= 1 && isBalanced(l) && isBalanced(r)

// ✅ one pass: return -1 as soon as a subtree is unbalanced → O(n)
```

## Coming in Level 2 / 3

- Level Order Traversal (+ zigzag), Right Side View, Count Good Nodes
- Lowest Common Ancestor, Construct from Preorder + Inorder
- Serialize/Deserialize, Flatten to Linked List, Path Sum II/III
- Max Path Sum, Binary Tree Cameras, Vertical Order (Level 3)

## Cheat sheet

```java
if (node == null) return ...;                 // ALWAYS first
boolean isLeaf = node.left == null && node.right == null;
int h = 1 + Math.max(h(node.left), h(node.right));
// BFS level size: for (int i = q.size(); i > 0; i--)
```

**Common bugs:** checking path sums at null instead of at leaves (a node with one child isn't a leaf) · forgetting `null` children in BFS · recursion depth on 10⁵-node skewed trees (use iteration if the interviewer asks).
