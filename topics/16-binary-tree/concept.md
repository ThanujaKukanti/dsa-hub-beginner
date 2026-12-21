# 16 · Binary Tree — Concept

A **binary tree** is a set of nodes where each node has a value and up to **two children** (left and right). Trees are the #1 interview topic after arrays: they train recursion, BFS and DFS.

---

## Vocabulary

```mermaid
graph TD
    A((1)):::root --> B((2))
    A --> C((3))
    B --> D((4))
    B --> E((5))
    C --> F((6))
    classDef root fill:#ffe08a
```

```
              1          ← root (depth 0)
            /   \
           2     3       ← depth 1     2 is the parent of 4 and 5
          / \     \
         4   5     6     ← leaves (no children), depth 2
height of the tree = 3 levels (or 2 edges; say which one you mean!)
```

| Term | Meaning |
|---|---|
| root | top node (no parent) |
| leaf | node with no children |
| depth of a node | number of edges from the root |
| height of a tree | levels on the longest root-to-leaf path |
| subtree | a node and all its descendants |
| balanced | every node's left/right heights differ by ≤ 1 |
| complete | all levels full except the last, filled left to right (heaps!) |
| perfect | all levels completely full: 2^h − 1 nodes |

```java
class TreeNode {                     // LeetCode's definition
    int val;
    TreeNode left, right;
    TreeNode(int val) { this.val = val; }
}
```

**LeetCode notation:** `[1,2,3,4,5,null,6]` lists the tree level by level, with `null` for missing children.

## DFS traversals (recursion)

```
        1
       / \
      2   3
     / \
    4   5

pre-order  (node, left, right):  1 2 4 5 3     ← copy / serialize a tree
in-order   (left, node, right):  4 2 5 1 3     ← sorted order in a BST!
post-order (left, right, node):  4 5 2 3 1     ← compute children first (height, delete)
```

```java
void preorder(TreeNode n, List<Integer> out) {
    if (n == null) return;
    out.add(n.val);              // visit
    preorder(n.left, out);
    preorder(n.right, out);
}
// in-order: move out.add between the two calls; post-order: after them.
```

### Iterative in-order (with an explicit stack)

```java
List<Integer> inorder(TreeNode root) {
    List<Integer> out = new ArrayList<>();
    Deque<TreeNode> st = new ArrayDeque<>();
    TreeNode cur = root;
    while (cur != null || !st.isEmpty()) {
        while (cur != null) { st.push(cur); cur = cur.left; }   // go all the way left
        cur = st.pop();
        out.add(cur.val);                                        // visit
        cur = cur.right;                                         // then the right subtree
    }
    return out;
}
```

## BFS: level-order traversal (queue)

```java
Queue<TreeNode> q = new ArrayDeque<>();
if (root != null) q.offer(root);
while (!q.isEmpty()) {
    int size = q.size();                 // nodes on this level
    for (int i = 0; i < size; i++) {
        TreeNode n = q.poll();
        // visit n
        if (n.left != null) q.offer(n.left);
        if (n.right != null) q.offer(n.right);
    }
}
```
```
level 0: 1
level 1: 2 3
level 2: 4 5
```

## Thinking recursively about trees

Almost every tree problem has this shape:
```
solve(node):
    if node == null: return BASE
    left  = solve(node.left)        // trust it (leap of faith)
    right = solve(node.right)
    return COMBINE(node.val, left, right)
```
| Problem | BASE | COMBINE |
|---|---|---|
| height | 0 | 1 + max(left, right) |
| count nodes | 0 | 1 + left + right |
| sum | 0 | val + left + right |
| same tree (two trees) | both null → true | values equal && same(left) && same(right) |

## Complexity

- Every traversal visits each node once: **O(n)** time.
- Recursion uses **O(h)** stack space: h = log n for a balanced tree, but h = n for a skewed (linked-list-like) tree.
- BFS uses **O(w)** queue space, w = max width (up to n/2 for the last level of a perfect tree).

## Basic implementation: build a tree from LeetCode notation

```java
static TreeNode build(Integer... v) {            // e.g. build(1, 2, 3, null, 5)
    if (v.length == 0 || v[0] == null) return null;
    TreeNode root = new TreeNode(v[0]);
    Queue<TreeNode> q = new ArrayDeque<>(List.of(root));
    for (int i = 1; i < v.length; ) {
        TreeNode n = q.poll();
        if (i < v.length && v[i] != null) q.offer(n.left = new TreeNode(v[i]));
        i++;
        if (i < v.length && v[i] != null) q.offer(n.right = new TreeNode(v[i]));
        i++;
    }
    return root;
}
```
(Every tree problem file in this repo uses this helper for its tests.)

---

Next: [patterns.md](patterns.md)
