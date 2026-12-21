# Path Sum

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#112 Path Sum](https://leetcode.com/problems/path-sum/) &nbsp;·&nbsp; **Topic:** Binary Tree

[← Previous](../05-symmetric-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../07-diameter-of-binary-tree/README.md)

## Problem

Given the `root` of a binary tree and an integer `targetSum`, return `true` if there is a **root-to-leaf** path whose values add up to `targetSum`. A leaf is a node with **no children**.

**Example 1**
```
Input:  root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22
              5
             / \
            4   8
           /   / \
          11  13  4
         /  \      \
        7    2      1
Output: true       (5 → 4 → 11 → 2)
```

**Example 2**
```
Input:  root = [1,2,3], targetSum = 5
Output: false      (paths: 1+2 = 3, 1+3 = 4)
```

**Example 3**
```
Input:  root = [], targetSum = 0
Output: false      (an empty tree has no paths)
```

**Constraints:** `0 <= nodes <= 5000`, `-1000 <= Node.val, targetSum <= 1000`

## Your task

1. Open [`PathSum.java`](PathSum.java) and write your code where it says `TODO`.
2. Run it from this folder: `java PathSum.java` (or `./judge.sh PathSum` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Pass the **remaining** sum down: at each node, subtract its value.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Only check `remaining == 0` at a **leaf**. A node with one child is not a leaf.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Top-down recursion: pass state to the children.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Recursive**
```
hasPathSum(n, remaining):
    if n == null: return false
    remaining -= n.val
    if n.left == null and n.right == null: return remaining == 0
    return hasPathSum(n.left, remaining) or hasPathSum(n.right, remaining)
```

**The classic bug**
```
❌ if (n == null) return remaining == 0;
```
For root `[1,2]` and target 1, this returns true via the **missing right child** of 1, but 1 isn't a leaf. The test "non-leaf trap" checks exactly this.

**Negative values:** you can't stop early when the running sum exceeds the target (values can be negative).

**Complexity:** Time **O(n)**, Space **O(h)**.

**Follow-ups (Level 2):** *Path Sum II* (return all such paths: backtracking with a list) and *Path Sum III* (paths that start anywhere: prefix sums + HashMap on the tree).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class PathSum {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) return false;
        int remaining = targetSum - root.val;
        if (root.left == null && root.right == null) return remaining == 0;
        return hasPathSum(root.left, remaining) || hasPathSum(root.right, remaining);
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: target 22
2. example 2: [1,2,3], 5
3. example 3: empty tree, 0
4. non-leaf trap: [1,2], target 1
5. negative values: [-2,null,-3], -5
6. single node equals target

</details>

---

[← Previous](../05-symmetric-tree/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../07-diameter-of-binary-tree/README.md)
