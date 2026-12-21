# Subtree of Another Tree

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#572 Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) &nbsp;·&nbsp; **Topic:** Binary Tree

[← Previous](../08-balanced-binary-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Given the roots of two binary trees `root` and `subRoot`, return `true` if there is a subtree of `root` with the **same structure and node values** as `subRoot`. A subtree consists of a node and **all** of its descendants (the tree itself counts as a subtree of itself).

**Example 1**
```
Input:  root = [3,4,5,1,2], subRoot = [4,1,2]
Output: true
```

**Example 2**
```
Input:  root = [3,4,5,1,2,null,null,null,null,0], subRoot = [4,1,2]
Output: false      (the 4-subtree in root also contains a 0 under 2)
```

**Constraints:** `1 <= nodes in root <= 2000`, `1 <= nodes in subRoot <= 1000`

## Your task

1. Open [`SubtreeOfAnotherTree.java`](SubtreeOfAnotherTree.java) and write your code where it says `TODO`.
2. Run it from this folder: `java SubtreeOfAnotherTree.java` (or `./judge.sh SubtreeOfAnotherTree` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

For each node of `root`, ask: is the tree starting here the **same tree** as `subRoot`? (You wrote `isSameTree` two problems ago.)

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

`isSubtree(r, s) = isSame(r, s) || isSubtree(r.left, s) || isSubtree(r.right, s)`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Two trees in lockstep**, tried at every node (recursion inside recursion).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach: same-tree check at every node**
```
isSubtree(r, s):
    if r == null: return false          // s is non-empty here
    if same(r, s): return true
    return isSubtree(r.left, s) or isSubtree(r.right, s)
same(a, b): see "Same Tree"
```

**Why example 2 is false:** the subtree must include **all** descendants. Node 4 in `root` has a grandchild 0 that `subRoot` doesn't have.

**Complexity:** Time **O(m·n)** worst case (a same-tree check of up to n nodes at each of m nodes), Space **O(h)**. Fine for the constraints (2000 × 1000).

**Faster (good follow-up answer): O(m + n)**
Serialize both trees with null markers (`"#"`) and separators (`",3,4,#,#,..."`), then check whether one string contains the other with **KMP** (Level 3) or hashing (Merkle hashes of subtrees). Separators matter: without them, value 2 could match inside 12.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class SubtreeOfAnotherTree {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) return false;
        if (same(root, subRoot)) return true;
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private boolean same(TreeNode a, TreeNode b) {
        if (a == null || b == null) return a == b;
        return a.val == b.val && same(a.left, b.left) && same(a.right, b.right);
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1
2. example 2: extra descendant
3. whole tree equals subRoot
4. leaf subtree
5. same values, different shape
6. value 2 vs 12 (no partial matches)

</details>

---

[← Previous](../08-balanced-binary-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
