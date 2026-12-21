# Balanced Binary Tree

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#110 Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) &nbsp;·&nbsp; **Topic:** Binary Tree

[← Previous](../07-diameter-of-binary-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../09-subtree-of-another-tree/README.md)

## Problem

Given a binary tree, determine whether it is **height-balanced**: for **every** node, the heights of its left and right subtrees differ by at most 1.

**Example 1**
```
Input:  root = [3,9,20,null,null,15,7]
Output: true
```

**Example 2**
```
Input:  root = [1,2,2,3,3,null,null,4,4]
           1
          / \
         2   2
        / \
       3   3
      / \
     4   4
Output: false      (at the root: left height 3, right height 1)
```

**Example 3**
```
Input:  root = []
Output: true
```

**Constraints:** `0 <= nodes <= 5000`

## Your task

1. Open [`BalancedBinaryTree.java`](BalancedBinaryTree.java) and write your code where it says `TODO`.
2. Run it from this folder: `java BalancedBinaryTree.java` (or `./judge.sh BalancedBinaryTree` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Checking `|height(left) - height(right)| <= 1` at every node, with a separate height function, recomputes heights over and over → O(n²).

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Compute height bottom-up, and return a special value (e.g. -1) as soon as any subtree is unbalanced. Propagate -1 upward.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Bottom-up recursion with an early "-1 = failure" signal.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Top-down (O(n²) worst case)**
```
isBalanced(n) = |h(n.left) − h(n.right)| ≤ 1 and isBalanced(n.left) and isBalanced(n.right)
```
`h()` walks the whole subtree each time, and it's called at every node.

**Bottom-up (O(n))**
```
check(n):                       // returns height, or -1 if unbalanced
    if n == null: return 0
    l = check(n.left);  if l == -1: return -1
    r = check(n.right); if r == -1: return -1
    if |l - r| > 1: return -1
    return 1 + max(l, r)
isBalanced(root) = check(root) != -1
```
Each node is visited once, and failure short-circuits.

**Note:** "balanced" must hold at **every** node, not only the root. Example 2 fails at the root, but other trees fail lower down (see the "unbalanced deep inside" test).

**Complexity:** Time **O(n)**, Space **O(h)**.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class BalancedBinaryTree {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public boolean isBalanced(TreeNode root) {
        return check(root) != -1;
    }

    private int check(TreeNode n) {
        if (n == null) return 0;
        int l = check(n.left);
        if (l == -1) return -1;
        int r = check(n.right);
        if (r == -1 || Math.abs(l - r) > 1) return -1;
        return 1 + Math.max(l, r);
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: balanced
2. example 2: unbalanced at the root
3. example 3: empty
4. root ok but a subtree is not
5. chain of 3 is not balanced
6. [perf] chain of 5000

</details>

---

[← Previous](../07-diameter-of-binary-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../09-subtree-of-another-tree/README.md)
