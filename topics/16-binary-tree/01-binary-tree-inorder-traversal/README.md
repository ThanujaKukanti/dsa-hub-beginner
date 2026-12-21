# Binary Tree Inorder Traversal

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#94 Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) &nbsp;·&nbsp; **Topic:** Binary Tree

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-maximum-depth-of-binary-tree/README.md)

## Problem

Given the `root` of a binary tree, return the **inorder** traversal of its values (left subtree, node, right subtree).

**Example 1**
```
Input:  root = [1,null,2,3]
        1
         \
          2
         /
        3
Output: [1,3,2]
```

**Example 2**
```
Input:  root = [1,2,3,4,5,null,8,null,null,6,7,9]
Output: [4,2,6,5,7,1,3,9,8]
```

**Example 3**
```
Input:  root = []
Output: []
```

**Constraints:** `0 <= number of nodes <= 100`, `-100 <= Node.val <= 100`

**Follow-up:** the recursive solution is trivial. Can you do it **iteratively**?

## Your task

1. Open [`BinaryTreeInorder.java`](BinaryTreeInorder.java) and write your code where it says `TODO`.
2. Run it from this folder: `java BinaryTreeInorder.java` (or `./judge.sh BinaryTreeInorder` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Recursive: `inorder(left)`, add `node.val`, `inorder(right)`.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Iterative: push nodes while going left; when you can't go left anymore, pop, visit, then move to the right child.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**DFS traversal** (in-order), recursive and with an explicit stack.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Recursive**
```
dfs(n): if n == null return; dfs(n.left); out.add(n.val); dfs(n.right)
```

**Iterative (simulates the call stack)**
```
cur = root, stack = []
while cur != null or stack not empty:
    while cur != null: stack.push(cur); cur = cur.left      // dive left
    cur = stack.pop()
    out.add(cur.val)                                       // visit
    cur = cur.right                                        // then the right subtree
```

**Dry run** `[1,null,2,3]`: push 1 → pop 1 (visit 1) → cur=2 → push 2, push 3 → pop 3 (visit) → pop 2 (visit) → **[1,3,2]**.

**Complexity:** Time **O(n)**; Space **O(h)** for the stack (h = height; O(n) when skewed).

**Follow-up: O(1) space, Morris traversal.** Temporarily link each node's in-order predecessor back to it, so you can return without a stack, and undo the links as you go. Worth knowing by name for SDE-2 interviews.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class BinaryTreeInorder {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        Deque<TreeNode> st = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) {
                st.push(cur);
                cur = cur.left;
            }
            cur = st.pop();
            out.add(cur.val);
            cur = cur.right;
        }
        return out;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [1,null,2,3]
2. example 2
3. example 3: empty
4. single node
5. left chain [3,2,null,1]
6. deep left chain (100000 nodes)

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-maximum-depth-of-binary-tree/README.md)
