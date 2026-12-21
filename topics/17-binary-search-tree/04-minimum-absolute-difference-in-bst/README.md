# Minimum Absolute Difference in BST

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#530 Minimum Absolute Difference in BST](https://leetcode.com/problems/minimum-absolute-difference-in-bst/) &nbsp;·&nbsp; **Topic:** Binary Search Tree (BST)

[← Previous](../03-convert-sorted-array-to-binary-search-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-two-sum-iv-input-is-a-bst/README.md)

## Problem

Given the `root` of a BST, return the **minimum absolute difference** between the values of any two different nodes.

**Example 1**
```
Input:  root = [4,2,6,1,3]
Output: 1
```

**Example 2**
```
Input:  root = [1,0,48,null,null,12,49]
Output: 1          (48 and 49)
```

**Constraints:** `2 <= nodes <= 10^4`, `0 <= Node.val <= 10^5`

(Same problem as LeetCode 783 *Minimum Distance Between BST Nodes*.)

## Your task

1. Open [`MinimumDifferenceInBST.java`](MinimumDifferenceInBST.java) and write your code where it says `TODO`.
2. Run it from this folder: `java MinimumDifferenceInBST.java` (or `./judge.sh MinimumDifferenceInBST` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

In a sorted list, the closest pair is always adjacent. How do you visit a BST's values in sorted order?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

In-order traversal, keeping the previously visited value. Compare each value with the previous one.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**In-order traversal = sorted sequence** (track the previous value).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Idea**
In-order visits values in ascending order, and the minimum gap in a sorted sequence is between **neighbours**. So compare each value with the one visited just before it.
```
prev = null, best = +∞
inorder(n):
    if n == null: return
    inorder(n.left)
    if prev != null: best = min(best, n.val - prev)
    prev = n.val
    inorder(n.right)
```

**Dry run** `[4,2,6,1,3]` → in-order 1,2,3,4,6 → gaps 1,1,1,2 → **1**.

**Why not compare each node with its children only?** The closest pair may be far apart in the tree: in example 2, 48 and 49 are parent and child, but in `[50,20,null,null,49]` the closest pair is 50 and 49 (grandparent and grandchild).

**Complexity:** Time **O(n)**, Space **O(h)**.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class MinimumDifferenceInBST {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    private Integer prev;
    private int best;

    private void inorder(TreeNode n) {
        if (n == null) return;
        inorder(n.left);
        if (prev != null) best = Math.min(best, n.val - prev);
        prev = n.val;
        inorder(n.right);
    }

    public int getMinimumDifference(TreeNode root) {
        prev = null;
        best = Integer.MAX_VALUE;
        inorder(root);
        return best;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [4,2,6,1,3]
2. example 2: [1,0,48,null,null,12,49]
3. two nodes
4. closest pair is not parent-child
5. big gaps

</details>

---

[← Previous](../03-convert-sorted-array-to-binary-search-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-two-sum-iv-input-is-a-bst/README.md)
