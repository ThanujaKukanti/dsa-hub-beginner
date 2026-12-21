# 17 · BST — Patterns & Cheat Sheet

**Signals:** "binary search tree", "BST", "sorted", "k-th smallest", "closest value", "range [low, high]", "build balanced from sorted".

---

## Pattern 1 · Walk down using the ordering

At each node, the rule tells you which side **can't** contain the answer.
```java
while (node != null && node.val != target) node = target < node.val ? node.left : node.right;
```
Problems: *Search in a BST*. Level 2: *LCA of a BST* (split point), *Closest Value*.

## Pattern 2 · Prune subtrees outside a range

```
rangeSum(node, low, high):
    node.val < low  → only the right subtree can contribute
    node.val > high → only the left subtree can contribute
    otherwise       → node.val + both sides
```
Problems: *Range Sum of BST*. Level 2: *Trim a BST*.

## Pattern 3 · In-order traversal = sorted sequence

Anything you'd do on a sorted array, do during an in-order walk, keeping the **previous** value:
```java
TreeNode prev = null;
void inorder(TreeNode n) {
    if (n == null) return;
    inorder(n.left);
    if (prev != null) { /* compare n.val with prev.val */ }
    prev = n;
    inorder(n.right);
}
```
Problems: *Minimum Absolute Difference in BST*. Level 2: *Validate BST*, *Kth Smallest*, *Recover BST*.

## Pattern 4 · Build balanced from sorted (divide & conquer)

```
[-10, -3, 0, 5, 9] → root = middle (0) → left from [-10,-3], right from [5,9]
            0
          /   \
        -10    5
          \     \
          -3     9
```
Problems: *Convert Sorted Array to BST*.

## Pattern 5 · Two sum on a BST

Options: HashSet during any traversal (O(n) space), or the in-order list + two pointers, or two BST iterators (forward and backward) for O(h) space.
Problems: *Two Sum IV - Input is a BST*.

## Coming in Level 2 / 3

- Validate BST (pass min/max bounds), Kth Smallest (in-order with a counter)
- LCA of a BST, Insert / Delete Node in a BST
- BST Iterator (controlled in-order with a stack)
- Recover BST (two swapped nodes), Serialize/Deserialize BST
- Count of smaller numbers via an augmented BST or Fenwick tree (Level 3)

## Cheat sheet

| Need | BST trick |
|---|---|
| sorted order | in-order traversal |
| min / max | leftmost / rightmost node |
| successor of x | smallest node > x: go right once then all the way left, or track it while searching |
| validate | `valid(n, low, high)`, children get narrower bounds |
| k-th smallest | in-order, count to k |
| sorted array → BST | middle = root, recurse |

**Common bugs:** validating only parent/child instead of full bounds · using `int` bounds that collide with `Integer.MIN_VALUE`/`MAX_VALUE` node values (use `long` or nullable bounds) · forgetting that duplicates may or may not be allowed (ask!).
