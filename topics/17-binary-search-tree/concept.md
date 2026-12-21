# 17 · Binary Search Tree (BST) — Concept

A **BST** is a binary tree with an ordering rule at **every** node:

> all values in the **left** subtree < node.val < all values in the **right** subtree

```
            8
          /   \
         3     10
        / \      \
       1   6      14
          / \    /
         4   7  13

in-order traversal: 1 3 4 6 7 8 10 13 14   ← always sorted!
```

That rule turns search into a binary search over a tree: at each node, go left or right.

---

## Operations

| Operation | Balanced BST | Skewed BST (worst) |
|---|---|---|
| search | O(log n) | O(n) |
| insert | O(log n) | O(n) |
| delete | O(log n) | O(n) |
| min / max | O(log n) | O(n) |
| in-order (sorted) listing | O(n) | O(n) |

A BST built from sorted input degenerates into a linked list:
```
insert 1,2,3,4:   1
                   \
                    2
                     \
                      3       height n → every operation O(n)
                       \
                        4
```
Self-balancing BSTs (**AVL**, **Red-Black**) keep the height at O(log n) automatically. Java's `TreeMap` and `TreeSet` are Red-Black trees.

## Basic implementation: search, insert, delete

```java
TreeNode search(TreeNode root, int val) {          // O(h)
    while (root != null && root.val != val)
        root = (val < root.val) ? root.left : root.right;
    return root;
}

TreeNode insert(TreeNode root, int val) {          // O(h), returns the (possibly new) root
    if (root == null) return new TreeNode(val);
    if (val < root.val) root.left = insert(root.left, val);
    else if (val > root.val) root.right = insert(root.right, val);
    return root;                                   // duplicates ignored
}

TreeNode delete(TreeNode root, int key) {          // O(h)
    if (root == null) return null;
    if (key < root.val) root.left = delete(root.left, key);
    else if (key > root.val) root.right = delete(root.right, key);
    else {
        if (root.left == null) return root.right;  // 0 or 1 child: lift the child up
        if (root.right == null) return root.left;
        TreeNode succ = root.right;                // 2 children: take the in-order successor
        while (succ.left != null) succ = succ.left;   // (smallest in the right subtree)
        root.val = succ.val;
        root.right = delete(root.right, succ.val);
    }
    return root;
}
```

Deleting a node with two children:
```
delete 3:         8                     8
                /   \                 /   \
               3     10      →       4     10
              / \                   / \
             1   6                 1   6
                / \                     \
               4   7                     7
successor of 3 = smallest value in its right subtree = 4
```

## Properties interviewers test

- **In-order = sorted.** Lets you solve "k-th smallest", "minimum difference", "two sum" and "validate BST".
- **Validating** needs **bounds**, not just parent-child checks:
  ```
      5
     / \
    1   6
       / \
      3   7      3 < 6 ✓ locally, but 3 is in 5's RIGHT subtree → invalid
  ```
- **Balanced BST from a sorted array:** pick the middle element as the root, recurse on both halves.

## Java's built-in BSTs

```java
TreeMap<Integer, String> map = new TreeMap<>();
map.put(5, "a");  map.firstKey();  map.lastKey();
map.floorKey(6);    // largest key <= 6
map.ceilingKey(6);  // smallest key >= 6
map.headMap(6);     // keys < 6 (a view)

TreeSet<Integer> set = new TreeSet<>();
set.add(3); set.first(); set.higher(3); set.lower(3); set.pollFirst();
```
All O(log n). Use them when you need "sorted + fast insert/delete", e.g. sliding-window medians, calendars, nearest values.

---

Next: [patterns.md](patterns.md)
