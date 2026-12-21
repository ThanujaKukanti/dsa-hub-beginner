# Invert Binary Tree

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#226 Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) &nbsp;·&nbsp; **Topic:** Binary Tree

[← Previous](../03-same-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-symmetric-tree/README.md)

## Problem

Given the `root` of a binary tree, invert it (mirror it left-to-right) and return its root.

**Example 1**
```
Input:  root = [4,2,7,1,3,6,9]
        4                  4
       / \                / \
      2   7     →        7   2
     / \ / \            / \ / \
    1  3 6  9          9  6 3  1
Output: [4,7,2,9,6,3,1]
```

**Example 2**
```
Input:  root = [2,1,3]
Output: [2,3,1]
```

**Constraints:** `0 <= number of nodes <= 100`

## Your task

1. Open [`InvertBinaryTree.java`](InvertBinaryTree.java) and write your code where it says `TODO`.
2. Run it from this folder: `java InvertBinaryTree.java` (or `./judge.sh InvertBinaryTree` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Swap the left and right children of the root. What remains to be done for each child?

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Modify the tree recursively** (swap at every node).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Recursive**
```
invert(n):
    if n == null: return null
    left = invert(n.left); right = invert(n.right)
    n.left = right; n.right = left
    return n
```
(Pre-order also works: swap first, then invert both children.)

**Iterative (BFS):** queue of nodes; for each, swap its children and enqueue them. Avoids deep recursion.

**Complexity:** Time **O(n)**, Space **O(h)** recursive / O(w) BFS.

**Trivia:** this is the famous problem the creator of Homebrew couldn't solve in a Google interview. It's easy once you think recursively.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class InvertBinaryTree {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode left = invertTree(root.left);
        TreeNode right = invertTree(root.right);
        root.left = right;
        root.right = left;
        return root;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1
2. example 2
3. edge: empty
4. only a left child
5. uneven tree

</details>

---

[← Previous](../03-same-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-symmetric-tree/README.md)
