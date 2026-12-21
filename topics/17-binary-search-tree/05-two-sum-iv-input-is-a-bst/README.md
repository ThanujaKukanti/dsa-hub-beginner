# Two Sum IV - Input is a BST

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#653 Two Sum IV - Input is a BST](https://leetcode.com/problems/two-sum-iv-input-is-a-bst/) &nbsp;·&nbsp; **Topic:** Binary Search Tree (BST)

[← Previous](../04-minimum-absolute-difference-in-bst/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Given the `root` of a BST and an integer `k`, return `true` if there are **two different nodes** whose values add up to `k`.

**Example 1**
```
Input:  root = [5,3,6,2,4,null,7], k = 9
Output: true       (2 + 7, or 3 + 6, or 4 + 5)
```

**Example 2**
```
Input:  root = [5,3,6,2,4,null,7], k = 28
Output: false
```

**Constraints:** `1 <= nodes <= 10^4`, `-10^4 <= Node.val <= 10^4`, `-10^5 <= k <= 10^5`

## Your task

1. Open [`TwoSumBST.java`](TwoSumBST.java) and write your code where it says `TODO`.
2. Run it from this folder: `java TwoSumBST.java` (or `./judge.sh TwoSumBST` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

This is Two Sum (topic 01) on a tree: any traversal plus a HashSet of seen values works.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Or use the BST: an in-order traversal gives a sorted list, then two pointers from both ends.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Complement lookup during a traversal** (or in-order + two pointers).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: DFS + HashSet** (works for any binary tree)
```
seen = {}
dfs(n): if n == null: return false
        if (k - n.val) in seen: return true
        seen.add(n.val)
        return dfs(n.left) or dfs(n.right)
```
O(n) time, O(n) space.

**Approach 2: in-order list + two pointers** (uses the BST)
```
vals = inorder(root)          // sorted
l = 0, r = len - 1
while l < r: sum = vals[l] + vals[r]; ==k → true; <k → l++; >k → r--
```
O(n) time, O(n) space.

**Approach 3 (follow-up): two BST iterators**, one ascending and one descending, each backed by a stack of size O(h). Same two-pointer logic in **O(h)** extra space. A strong SDE-2 answer.

**Pitfall:** "two different nodes": `k = 10` with a single node 5 must be false. Approach 1 checks before adding, so a node never pairs with itself.

**Complexity:** Time **O(n)**, Space **O(n)** (or O(h) with iterators).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class TwoSumBST {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public boolean findTarget(TreeNode root, int k) {
        return dfs(root, k, new HashSet<>());
    }

    private boolean dfs(TreeNode n, int k, Set<Integer> seen) {
        if (n == null) return false;
        if (seen.contains(k - n.val)) return true;
        seen.add(n.val);
        return dfs(n.left, k, seen) || dfs(n.right, k, seen);
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: k=9
2. example 2: k=28
3. node can't pair with itself: [5], k=10
4. negatives: [0,-1,2,-3,null,null,4], k=-4
5. pair across subtrees: [2,1,3], k=4

</details>

---

[← Previous](../04-minimum-absolute-difference-in-bst/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
