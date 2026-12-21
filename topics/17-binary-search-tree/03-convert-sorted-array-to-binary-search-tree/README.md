# Convert Sorted Array to Binary Search Tree

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#108 Convert Sorted Array to Binary Search Tree](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) &nbsp;·&nbsp; **Topic:** Binary Search Tree (BST)

[← Previous](../02-range-sum-of-bst/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-minimum-absolute-difference-in-bst/README.md)

## Problem

Given an integer array `nums` sorted in ascending order, convert it into a **height-balanced** BST (the depths of the two subtrees of every node differ by at most 1).

**Example 1**
```
Input:  nums = [-10,-3,0,5,9]
Output: [0,-3,9,-10,null,5]      ([0,-10,5,null,-3,null,9] is also accepted)
```

**Example 2**
```
Input:  nums = [1,3]
Output: [3,1]                    ([1,null,3] is also accepted)
```

**Constraints:** `1 <= nums.length <= 10^4`, strictly increasing.

*(Several trees are valid, so the tests check the properties: same in-order values, valid BST, height-balanced.)*

## Your task

1. Open [`SortedArrayToBST.java`](SortedArrayToBST.java) and write your code where it says `TODO`.
2. Run it from this folder: `java SortedArrayToBST.java` (or `./judge.sh SortedArrayToBST` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Which element should be the root so that both sides have (almost) the same number of nodes?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

The middle element. Then build the left subtree from the left half and the right subtree from the right half, recursively.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Divide & conquer: middle element as root.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
build(lo, hi):
    if lo > hi: return null
    mid = (lo + hi) / 2
    node = new TreeNode(nums[mid])
    node.left  = build(lo, mid - 1)
    node.right = build(mid + 1, hi)
    return node
return build(0, n - 1)
```

**Why balanced?** Each half has either ⌊k/2⌋ or ⌈k/2⌉ elements, so sizes (and therefore heights) differ by at most 1 at every node.
**Why a BST?** Everything left of `mid` is smaller and everything right of it is larger: the sorted order guarantees it.

**Dry run** `[-10,-3,0,5,9]`: mid=2 → root 0; left `[-10,-3]` → mid -10, right child -3; right `[5,9]` → mid 5, right child 9.

**Complexity:** Time **O(n)** (each element becomes one node), Space **O(log n)** recursion (the tree is balanced).

**Pitfall:** creating subarray copies (`Arrays.copyOfRange`) makes it O(n log n) time and memory. Pass indices instead.

**Follow-up (Level 2):** *Convert Sorted List to BST*. Without random access, use slow/fast to find the middle (O(n log n)), or build in in-order fashion while advancing a list pointer (O(n)).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class SortedArrayToBST {

    static class TreeNode {   // same as LeetCode's definition
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public TreeNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private TreeNode build(int[] nums, int lo, int hi) {
        if (lo > hi) return null;
        int mid = (lo + hi) >>> 1;
        TreeNode node = new TreeNode(nums[mid]);
        node.left = build(nums, lo, mid - 1);
        node.right = build(nums, mid + 1, hi);
        return node;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 1 tests check</b></summary>

1. 10000 elements

</details>

---

[← Previous](../02-range-sum-of-bst/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-minimum-absolute-difference-in-bst/README.md)
