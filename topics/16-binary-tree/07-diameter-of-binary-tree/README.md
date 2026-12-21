# Diameter of Binary Tree

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#543 Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) &nbsp;·&nbsp; **Topic:** Binary Tree

[← Previous](../06-path-sum/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../08-balanced-binary-tree/README.md)

## Problem

Given the `root` of a binary tree, return the length of its **diameter**: the number of **edges** on the longest path between any two nodes. The path may or may not pass through the root.

**Example 1**
```
Input:  root = [1,2,3,4,5]
          1
         / \
        2   3
       / \
      4   5
Output: 3          (4 → 2 → 1 → 3, or 5 → 2 → 1 → 3)
```

**Example 2**
```
Input:  root = [1,2]
Output: 1
```

**Constraints:** `1 <= nodes <= 10^4`, `-100 <= Node.val <= 100`

## Your task

1. Open [`DiameterOfBinaryTree.java`](DiameterOfBinaryTree.java) and write your code where it says `TODO`.
2. Run it from this folder: `java DiameterOfBinaryTree.java` (or `./judge.sh DiameterOfBinaryTree` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

The longest path has a highest node. Through that node, the path goes down the left as far as possible and down the right as far as possible.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Compute heights bottom-up. At each node, `left height + right height` is a candidate diameter. Keep the max in a field while the function returns the height.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Bottom-up recursion with a global answer** (return the height, record the best path).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Naive:** for every node, compute height(left) + height(right) with a separate height function → O(n²) on skewed trees.

**One pass (O(n))**
```
best = 0
height(n):
    if n == null: return 0
    l = height(n.left); r = height(n.right)
    best = max(best, l + r)          // longest path THROUGH n, in edges
    return 1 + max(l, r)             // height of n, for its parent
```
The function **returns** the height but **records** the diameter. This "return one thing, update another" trick is key for many hard tree problems (e.g. *Binary Tree Maximum Path Sum*).

**Dry run** `[1,2,3,4,5]`: h(4)=h(5)=1 → at 2: best = 2, h(2)=2 → h(3)=1 → at 1: best = max(2, 2+1) = **3**.

**Why "may not pass through the root"?**
```
        1
       /
      2
     / \
    3   4
   /     \
  5       6        diameter = 4 (5-3-2-4-6), entirely below the root
```

**Complexity:** Time **O(n)**, Space **O(h)**.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class DiameterOfBinaryTree {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    private int best;

    private int height(TreeNode n) {
        if (n == null) return 0;
        int l = height(n.left), r = height(n.right);
        best = Math.max(best, l + r);
        return 1 + Math.max(l, r);
    }

    public int diameterOfBinaryTree(TreeNode root) {
        best = 0;
        height(root);
        return best;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [1,2,3,4,5]
2. example 2: [1,2]
3. single node
4. not through the root
5. [perf] chain of 100000 (recomputing heights is too slow)

</details>

---

[← Previous](../06-path-sum/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../08-balanced-binary-tree/README.md)
