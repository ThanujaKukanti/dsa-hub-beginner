# Maximum Depth of Binary Tree

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#104 Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) &nbsp;·&nbsp; **Topic:** Binary Tree

[← Previous](../01-binary-tree-inorder-traversal/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-same-tree/README.md)

## Problem

Given the `root` of a binary tree, return its **maximum depth**: the number of nodes along the longest path from the root down to the farthest leaf.

**Example 1**
```
Input:  root = [3,9,20,null,null,15,7]
        3
       / \
      9  20
         / \
        15  7
Output: 3
```

**Example 2**
```
Input:  root = [1,null,2]
Output: 2
```

**Constraints:** `0 <= number of nodes <= 10^4`, `-100 <= Node.val <= 100`

## Your task

1. Open [`MaxDepthBinaryTree.java`](MaxDepthBinaryTree.java) and write your code where it says `TODO`.
2. Run it from this folder: `java MaxDepthBinaryTree.java` (or `./judge.sh MaxDepthBinaryTree` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

The depth of a tree = 1 + the larger depth of its two subtrees. What's the depth of an empty tree?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Iterative alternative: BFS and count the levels.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Bottom-up recursion** (post-order: children first, then combine).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Recursive (DFS)**
```
maxDepth(n) = 0                                       if n == null
            = 1 + max(maxDepth(n.left), maxDepth(n.right))
```

**Dry run:** depth(9)=1, depth(15)=depth(7)=1 → depth(20)=2 → depth(3)=1+max(1,2)=**3**.

**Iterative (BFS):** process the tree level by level with a queue, incrementing a counter per level.

**Complexity:** Time **O(n)**; Space **O(h)** for DFS (up to O(n) on a skewed tree), **O(w)** for BFS (w = max width).

**Related:** *Minimum Depth* (Level 2-ish trap): the min depth must end at a **leaf**, so a node with one child doesn't count its null side. `1 + min(left, right)` is wrong there.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class MaxDepthBinaryTree {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [3,9,20,null,null,15,7]
2. example 2: [1,null,2]
3. edge: empty
4. single node
5. deep on the left only
6. skewed chain of 10000

</details>

---

[← Previous](../01-binary-tree-inorder-traversal/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-same-tree/README.md)
