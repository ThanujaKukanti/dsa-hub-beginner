# Same Tree

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#100 Same Tree](https://leetcode.com/problems/same-tree/) &nbsp;·&nbsp; **Topic:** Binary Tree

[← Previous](../02-maximum-depth-of-binary-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-invert-binary-tree/README.md)

## Problem

Given the roots of two binary trees `p` and `q`, return `true` if they are the **same**: structurally identical, with the same values in the same places.

**Example 1**
```
Input:  p = [1,2,3], q = [1,2,3]
Output: true
```

**Example 2**
```
Input:  p = [1,2], q = [1,null,2]
Output: false      (2 is a left child in p, a right child in q)
```

**Example 3**
```
Input:  p = [1,2,1], q = [1,1,2]
Output: false
```

**Constraints:** `0 <= nodes in each tree <= 100`

## Your task

1. Open [`SameTree.java`](SameTree.java) and write your code where it says `TODO`.
2. Run it from this folder: `java SameTree.java` (or `./judge.sh SameTree` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Two trees are the same if their roots match and their left subtrees are the same and their right subtrees are the same.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Base cases: both null → true; exactly one null → false.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Two trees in lockstep** (recursion on pairs of nodes).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Recursion**
```
same(a, b):
    if a == null and b == null: return true
    if a == null or b == null: return false      // shapes differ
    return a.val == b.val and same(a.left, b.left) and same(a.right, b.right)
```
Compact form: `if (a == null || b == null) return a == b;`

**Complexity:** Time **O(min(n, m))** (stops at the first difference), Space **O(h)**.

**Why not compare traversals?** In-order alone is ambiguous (different shapes can give the same list). Pre-order **with null markers** does work: that's serialization (Level 2).

This helper is reused in *Symmetric Tree* (mirrored pairs) and *Subtree of Another Tree*.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class SameTree {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null || q == null) return p == q;
        return p.val == q.val && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: same
2. example 2: different shape
3. example 3: swapped values
4. both empty
5. one empty
6. differ deep down

</details>

---

[← Previous](../02-maximum-depth-of-binary-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-invert-binary-tree/README.md)
