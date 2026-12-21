# 21 · Backtracking — Patterns & Cheat Sheet

**Signals:** "all possible", "every combination / subset / permutation", "generate", "list all paths", small constraints (n ≤ 15ish), "does any arrangement exist".

```mermaid
flowchart TD
    A{What are you generating?} --> B[Subsets<br/>take or skip each item]
    A --> C[Permutations<br/>order matters, use each once]
    A --> D[Combinations<br/>choose k, order doesn't matter]
    A --> E[Paths<br/>DFS with a path list]
    A --> F[Choose k out of a fixed set<br/>with constraints]
    B --> B1[Sum of All Subset XOR Totals]
    E --> E1[Binary Tree Paths]
    F --> F1[Binary Watch]
```

---

## Pattern 1 · Subsets: take or skip

```java
void dfs(int i, State s) {
    if (i == n) { record(s); return; }
    dfs(i + 1, s.with(nums[i]));    // take
    dfs(i + 1, s);                  // skip
}
```
When the state is a single number (like a running XOR or sum), pass it as a parameter: nothing to undo!
Problems: *Sum of All Subset XOR Totals*. Level 2: *Subsets*, *Subsets II* (duplicates).

## Pattern 2 · Paths in a tree (DFS + path)

```java
void dfs(TreeNode n, StringBuilder path, List<String> out) {
    int len = path.length();
    path.append(n.val);
    if (leaf(n)) out.add(path.toString());
    else { path.append("->"); if (n.left != null) dfs(n.left, path, out); if (n.right != null) dfs(n.right, path, out); }
    path.setLength(len);            // undo: restore the builder to its old length
}
```
Problems: *Binary Tree Paths*. Level 2: *Path Sum II*.

## Pattern 3 · Choose k from a fixed set (combinations), or count bits

Pick `k` LEDs out of 10 → combinations. When the set is tiny (10 bits), **enumerate all values and filter** with `Integer.bitCount`: often simpler and just as fast.
Problems: *Binary Watch*.

## Pattern 4 · Permutations (Level 2)

`used[]` array, or swap-in-place. Duplicates → sort + `if (i > 0 && nums[i] == nums[i-1] && !used[i-1]) continue`.

## Pattern 5 · Combination sum / target (Level 2)

Start index to avoid reordering duplicates; prune when the remaining target < 0.

## Pattern 6 · Grid search (Level 2)

*Word Search*: mark the cell visited, try 4 directions, unmark.

## Coming in Level 2 / 3

- Subsets, Subsets II, Permutations, Permutations II, Combinations
- Combination Sum I/II, Letter Combinations of a Phone Number, Generate Parentheses
- Palindrome Partitioning, Word Search
- N-Queens, Sudoku Solver, Word Search II (trie + backtracking), Expression Add Operators (Level 3)

## Cheat sheet

```java
List<List<Integer>> res = new ArrayList<>();
void bt(int start, List<Integer> path) {
    res.add(new ArrayList<>(path));            // record (copy!) at every node for subsets
    for (int i = start; i < n; i++) {
        path.add(nums[i]);
        bt(i + 1, path);                       // i + 1: each element at most once
        path.remove(path.size() - 1);          // undo
    }
}
```

| Variation | Change |
|---|---|
| reuse elements | recurse with `i` instead of `i + 1` |
| fixed size k | record only when `path.size() == k` |
| order matters | loop from 0 with a `used[]` array |
| skip duplicates | sort, then `if (i > start && a[i] == a[i-1]) continue;` |
