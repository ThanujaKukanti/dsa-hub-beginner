# 21 · Backtracking — Concept

**Backtracking** explores every candidate solution by making one choice at a time, recursing, and then **undoing** the choice ("backtracking") to try the next one. It's a depth-first search over a **decision tree**.

Use it when the problem asks for **all** combinations, subsets, arrangements or paths, or whether **any** valid one exists.

---

## The decision tree

All subsets of `[1, 2, 3]`: at each element, decide **take it** or **skip it**.

```mermaid
graph TD
    R["[ ]"] -->|take 1| A["[1]"]
    R -->|skip 1| B["[ ]"]
    A -->|take 2| C["[1,2]"]
    A -->|skip 2| D["[1]"]
    B -->|take 2| E["[2]"]
    B -->|skip 2| F["[ ]"]
    C -->|take 3| G["[1,2,3]"]
    C -->|skip 3| H["[1,2]"]
    D -->|take 3| I["[1,3]"]
    D -->|skip 3| J["[1]"]
    E -->|take 3| K["[2,3]"]
    E -->|skip 3| L["[2]"]
    F -->|take 3| M["[3]"]
    F -->|skip 3| N["[ ]"]
```
8 leaves = 2³ subsets. **Backtracking = a DFS over this tree**, building the current path as you go down and undoing it as you come back up.

## The universal template

```java
void backtrack(State state, List<Result> results) {
    if (isComplete(state)) {               // reached a leaf
        results.add(copyOf(state));        // COPY: the state keeps changing afterwards!
        return;
    }
    for (Choice c : choices(state)) {
        if (!isValid(state, c)) continue;  // prune: skip dead branches early
        make(state, c);                    // 1. choose
        backtrack(state, results);         // 2. explore
        undo(state, c);                    // 3. un-choose (backtrack)
    }
}
```

## Basic implementation: subsets and permutations

```java
// all subsets: include/exclude each element
void subsets(int[] nums, int i, List<Integer> path, List<List<Integer>> out) {
    if (i == nums.length) { out.add(new ArrayList<>(path)); return; }
    path.add(nums[i]);                    // take nums[i]
    subsets(nums, i + 1, path, out);
    path.remove(path.size() - 1);         // undo
    subsets(nums, i + 1, path, out);      // skip nums[i]
}

// all permutations: pick any unused element for the next position
void permute(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> out) {
    if (path.size() == nums.length) { out.add(new ArrayList<>(path)); return; }
    for (int i = 0; i < nums.length; i++) {
        if (used[i]) continue;
        used[i] = true;  path.add(nums[i]);
        permute(nums, used, path, out);
        used[i] = false; path.remove(path.size() - 1);
    }
}
```

## Complexity: usually exponential, and that's expected

| Problem | Number of results | Time |
|---|---|---|
| subsets of n | 2ⁿ | O(n · 2ⁿ) |
| permutations of n | n! | O(n · n!) |
| combinations C(n, k) | n! / (k!(n−k)!) | O(k · C(n,k)) |
| root-to-leaf paths in a tree | ≤ number of leaves | O(n · h) |

That's why backtracking problems have **small n** (≤ 10–20). Read the constraints and you'll recognise them.

**Pruning** (skipping branches that can't lead to a valid answer) doesn't change the worst-case Big-O, but it often makes the real running time orders of magnitude smaller.

## Backtracking vs plain recursion vs DP

| | Recursion | Backtracking | DP |
|---|---|---|---|
| goal | compute a value | list all solutions / find one | optimal value or count |
| state | passed down | shared, mutated and **undone** | stored in a table |
| repeated subproblems? | maybe | rarely matter | essential (memoised) |

## Classic bugs

- Adding `path` itself to the results instead of a **copy** (`new ArrayList<>(path)`): every result ends up identical (and empty).
- Forgetting to **undo** a change, so state leaks between branches.
- Generating duplicates when the input has duplicates (fix: sort + skip equal neighbours, Level 2).

---

Next: [patterns.md](patterns.md)
