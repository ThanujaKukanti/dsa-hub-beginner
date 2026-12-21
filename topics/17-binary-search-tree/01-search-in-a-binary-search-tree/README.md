# Search in a Binary Search Tree

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#700 Search in a Binary Search Tree](https://leetcode.com/problems/search-in-a-binary-search-tree/) &nbsp;·&nbsp; **Topic:** Binary Search Tree (BST)

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-range-sum-of-bst/README.md)

## Problem

You're given the `root` of a BST and an integer `val`. Find the node whose value equals `val` and return the **subtree** rooted at it. If no such node exists, return `null`.

**Example 1**
```
Input:  root = [4,2,7,1,3], val = 2
         4
        / \
       2   7
      / \
     1   3
Output: [2,1,3]
```

**Example 2**
```
Input:  root = [4,2,7,1,3], val = 5
Output: []
```

**Constraints:** `1 <= nodes <= 5000`, `1 <= Node.val, val <= 10^7`, valid BST.

## Your task

1. Open [`SearchInBST.java`](SearchInBST.java) and write your code where it says `TODO`.
2. Run it from this folder: `java SearchInBST.java` (or `./judge.sh SearchInBST` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Compare `val` with the current node: smaller → go left, larger → go right.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Walk down using the BST ordering.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Iterative (O(1) space)**
```
while root != null and root.val != val:
    root = val < root.val ? root.left : root.right
return root
```

**Recursive:** `if root == null or root.val == val: return root; return search(val < root.val ? left : right)`.

**Complexity:** Time **O(h)**: O(log n) if balanced, O(n) if skewed. Space O(1) iterative, O(h) recursive.

**Why not search the whole tree?** That's O(n) and ignores the BST property. Interviewers want you to use the structure you're given.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class SearchInBST {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public TreeNode searchBST(TreeNode root, int val) {
        while (root != null && root.val != val) root = (val < root.val) ? root.left : root.right;
        return root;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: find 2
2. example 2: 5 not present
3. value at the root
4. leaf
5. skewed BST of 100000, find the deepest

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-range-sum-of-bst/README.md)
