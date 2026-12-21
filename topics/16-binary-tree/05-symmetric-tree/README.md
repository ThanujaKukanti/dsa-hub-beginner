# Symmetric Tree

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#101 Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) &nbsp;·&nbsp; **Topic:** Binary Tree

[← Previous](../04-invert-binary-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-path-sum/README.md)

## Problem

Given the `root` of a binary tree, check whether it is a **mirror of itself** (symmetric around its centre).

**Example 1**
```
Input:  root = [1,2,2,3,4,4,3]
          1
        /   \
       2     2
      / \   / \
     3   4 4   3
Output: true
```

**Example 2**
```
Input:  root = [1,2,2,null,3,null,3]
Output: false
```

**Constraints:** `1 <= number of nodes <= 1000`

**Follow-up:** solve it both recursively and iteratively.

## Your task

1. Open [`SymmetricTree.java`](SymmetricTree.java) and write your code where it says `TODO`.
2. Run it from this folder: `java SymmetricTree.java` (or `./judge.sh SymmetricTree` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

The tree is symmetric if the left subtree is a mirror of the right subtree. When are two trees mirrors of each other?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

`mirror(a, b)`: values equal, and `mirror(a.left, b.right)` and `mirror(a.right, b.left)`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Two trees in lockstep**, mirrored (outer pair, inner pair).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Recursive**
```
isSymmetric(root) = mirror(root.left, root.right)
mirror(a, b):
    if a == null or b == null: return a == b
    return a.val == b.val and mirror(a.left, b.right) and mirror(a.right, b.left)
```
```
      2     2
     / \   / \
    3   4 4   3      outer pair: (3, 3)   inner pair: (4, 4)
```

**Iterative:** a queue of node **pairs**: start with (left, right); for each pair, compare, then enqueue (a.left, b.right) and (a.right, b.left).

**Complexity:** Time **O(n)**, Space **O(h)**.

**Common wrong idea:** "the in-order traversal is a palindrome". It fails for trees like `[1,2,2,2,null,2]`. Structure matters, not just values.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class SymmetricTree {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public boolean isSymmetric(TreeNode root) {
        return root == null || mirror(root.left, root.right);
    }

    private boolean mirror(TreeNode a, TreeNode b) {
        if (a == null || b == null) return a == b;
        return a.val == b.val && mirror(a.left, b.right) && mirror(a.right, b.left);
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: symmetric
2. example 2: not symmetric
3. single node
4. in-order palindrome trap [1,2,2,2,null,2]
5. values differ [1,2,3]
6. one side missing [1,2]

</details>

---

[← Previous](../04-invert-binary-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-path-sum/README.md)
