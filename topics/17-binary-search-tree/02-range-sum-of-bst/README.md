# Range Sum of BST

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#938 Range Sum of BST](https://leetcode.com/problems/range-sum-of-bst/) &nbsp;·&nbsp; **Topic:** Binary Search Tree (BST)

[← Previous](../01-search-in-a-binary-search-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-convert-sorted-array-to-binary-search-tree/README.md)

## Problem

Given the `root` of a BST and two integers `low` and `high`, return the **sum** of the values of all nodes with a value in the inclusive range `[low, high]`.

**Example 1**
```
Input:  root = [10,5,15,3,7,null,18], low = 7, high = 15
Output: 32         (7 + 10 + 15)
```

**Example 2**
```
Input:  root = [10,5,15,3,7,13,18,1,null,6], low = 6, high = 10
Output: 23         (6 + 7 + 10)
```

**Constraints:** `1 <= nodes <= 2 * 10^4`, values unique, `1 <= low <= high <= 10^5`.

## Your task

1. Open [`RangeSumOfBST.java`](RangeSumOfBST.java) and write your code where it says `TODO`.
2. Run it from this folder: `java RangeSumOfBST.java` (or `./judge.sh RangeSumOfBST` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

A full traversal summing in-range values works in O(n). Can the BST property let you skip whole subtrees?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

If `node.val < low`, nothing in its **left** subtree can be in range. If `node.val > high`, skip its **right** subtree.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Prune subtrees outside a range** (DFS with BST pruning).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
rangeSum(n):
    if n == null: return 0
    if n.val < low:  return rangeSum(n.right)      // left side is even smaller
    if n.val > high: return rangeSum(n.left)       // right side is even bigger
    return n.val + rangeSum(n.left) + rangeSum(n.right)
```

**Dry run (example 1):** 10 in range → +10, explore both → 5 < 7 → only its right (7 → +7) → 15 in range → +15, its left is null, its right 18 > 15 → only left (null) → **32**.

**Complexity:** Time **O(n)** worst case, but only **O(h + k)** where k = number of nodes in range when the tree is balanced. Space **O(h)**.

**Iterative version:** use a stack and push only the children that can still contribute.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class RangeSumOfBST {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public int rangeSumBST(TreeNode root, int low, int high) {
        if (root == null) return 0;
        if (root.val < low) return rangeSumBST(root.right, low, high);
        if (root.val > high) return rangeSumBST(root.left, low, high);
        return root.val + rangeSumBST(root.left, low, high) + rangeSumBST(root.right, low, high);
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [7,15]
2. example 2: [6,10]
3. range covers everything
4. range covers nothing
5. single-value range

</details>

---

[← Previous](../01-search-in-a-binary-search-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-convert-sorted-array-to-binary-search-tree/README.md)
