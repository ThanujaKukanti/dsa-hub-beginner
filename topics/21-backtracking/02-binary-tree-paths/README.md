# Binary Tree Paths

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#257 Binary Tree Paths](https://leetcode.com/problems/binary-tree-paths/) &nbsp;·&nbsp; **Topic:** Backtracking

[← Previous](../01-sum-of-all-subset-xor-totals/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-binary-watch/README.md)

## Problem

Given the `root` of a binary tree, return **all root-to-leaf paths** as strings like `"1->2->5"`, in any order (the tests sort them).

**Example 1**
```
Input:  root = [1,2,3,null,5]
        1
       / \
      2   3
       \
        5
Output: ["1->2->5","1->3"]
```

**Example 2**
```
Input:  root = [1]
Output: ["1"]
```

**Constraints:** `1 <= nodes <= 100`, `-100 <= Node.val <= 100`

## Your task

1. Open [`BinaryTreePaths.java`](BinaryTreePaths.java) and write your code where it says `TODO`.
2. Run it from this folder: `java BinaryTreePaths.java` (or `./judge.sh BinaryTreePaths` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

DFS from the root, carrying the path so far. When you reach a leaf, record the path.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

With a shared StringBuilder, remember its length before appending and restore it after exploring the children (that's the "undo").

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Paths in a tree: DFS with a path that's built and undone** (backtracking).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach A: pass a new String down (simple)**
```
dfs(n, path):
    path = path + n.val
    if leaf: add path
    else: dfs(n.left, path + "->"), dfs(n.right, path + "->")
```
Each concatenation copies the string, so O(n · h) in total. Fine here.

**Approach B: shared StringBuilder + undo (real backtracking)**
```
dfs(n, sb):
    len = sb.length()
    sb.append(n.val)
    if leaf: out.add(sb.toString())
    else:
        sb.append("->")
        if n.left: dfs(n.left, sb)
        if n.right: dfs(n.right, sb)
    sb.setLength(len)          // undo everything this call appended
```

**Dry run** `[1,2,3,null,5]`: "1" → "1->2" → "1->2->5" (leaf, record) → back to "1->2" → back to "1" → "1->3" (leaf, record).

**Complexity:** Time **O(n · h)** (copying each path into the output), Space **O(h)** for recursion and path.

**Pitfall:** a node with one child isn't a leaf. Only record when **both** children are null.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class BinaryTreePaths {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public List<String> binaryTreePaths(TreeNode root) {
        List<String> out = new ArrayList<>();
        if (root != null) dfs(root, new StringBuilder(), out);
        return out;
    }

    private void dfs(TreeNode n, StringBuilder sb, List<String> out) {
        int len = sb.length();
        sb.append(n.val);
        if (n.left == null && n.right == null) {
            out.add(sb.toString());
        } else {
            sb.append("->");
            if (n.left != null) dfs(n.left, sb, out);
            if (n.right != null) dfs(n.right, sb, out);
        }
        sb.setLength(len);
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [1,2,3,null,5]
2. example 2: [1]
3. negative values
4. one-child nodes are not leaves
5. full tree of 7

</details>

---

[← Previous](../01-sum-of-all-subset-xor-totals/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-binary-watch/README.md)
