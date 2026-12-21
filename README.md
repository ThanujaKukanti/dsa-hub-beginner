# DSA in Java · Level 1 · Concepts + Easy

> Part 1 of a 3-level interview prep path, written for an SDE-2 switch to companies like Google and Amazon.
>
> **Level 1 (this repo): Concepts + Easy** → Level 2: Medium + pattern building → Level 3: Hard + deep explanations

This level builds the base: every core data structure and algorithm, how to implement it, the basic patterns, and **116 hand-picked LeetCode Easy problems** across **26 topics**, ordered so difficulty rises gradually.

---

## 📁 How the repo is organised

```
.
├── README.md                ← you are here (roadmap + how to use)
├── PROGRESS.md              ← tick problems off, plan revisions
├── judge.sh / judge.bat     ← run tests from the repo root
└── topics/
    └── 01-arrays-and-hashing/
        ├── README.md        ← topic home: study order + problem list
        ├── concept.md       ← how the data structure works + basic implementation
        ├── patterns.md      ← patterns, templates, cheat sheet, diagrams
        ├── 01-concatenation-of-array/
        │   ├── README.md                 ← problem statement (hints & solution are collapsed)
        │   └── ConcatenationOfArray.java ← write your code here, run it to judge
        └── 02-.../
```

## 🛠️ Setup (one time)

1. Install **JDK 17 or newer** (Temurin from [adoptium.net](https://adoptium.net) is fine). Check: `java -version`.
2. Clone or open this folder in **VS Code** (with the *Extension Pack for Java*) or **IntelliJ IDEA**.
3. That's it: no Maven, no Gradle, no libraries. Each problem file runs on its own.

## ▶️ Solving a problem

1. Open the problem folder. Read `README.md` (GitHub shows it automatically).
2. Open the `.java` file and write your code where it says `TODO`. The method signature is **the same as on LeetCode**.
3. Run it, which works like LeetCode **Submit**:
   ```bash
   cd topics/01-arrays-and-hashing/05-two-sum
   java TwoSum.java
   # or from the repo root:
   ./judge.sh TwoSum          # Windows: judge.bat TwoSum
   ```
4. You'll see a verdict per test, and the result at the end:
   ```
     1.   example 1: nums=[2,7,11,15], target=9          PASS (1 ms)
     2.   example 2: nums=[3,2,4], target=6              FAIL  Wrong Answer
               expected: [1, 2]
               got     : [0, 0]
     ...
     NOT ACCEPTED   5 / 7 tests passed
   ```
   The judge also reports **Runtime Error** (with the line number) and **Time Limit Exceeded**.
   Tests marked **[perf]** use large inputs, sometimes larger than LeetCode's limits, to check that you've reached the optimal complexity.
5. Once ACCEPTED, submit on LeetCode with the link at the top of the problem README.
6. Then open **📖 Explanation** and **✅ Solution** to compare. Even when you passed, the explanation often shows a better approach or a follow-up question.

> **IntelliJ users:** the easiest way is IntelliJ's built-in terminal with `java TwoSum.java`. To use the green ▶ button instead, right-click `topics` → *Mark Directory as* → *Sources Root*. Ignore the "package name" warning: the files deliberately have no package so they run anywhere.

## 🧭 How to study (please read)

- **Go topic by topic, in order.** For each topic: `concept.md` → `patterns.md` → problems in order.
- **Timebox:** about 20 min of thinking before Hint 1, then about 10 min per further hint. Easy problems should take under 20–25 min after a few topics.
- **Explain out loud** as you code: approach, complexity, edge cases. That's what interviews grade.
- **Write the complexity** as a comment above your method before you run the tests.
- **Spaced revision:** re-solve every problem you needed a hint for **after 3 days and after 2 weeks** (track it in `PROGRESS.md`).
- Finish Level 1 before Level 2. Level 2 assumes every concept here.

## 🗺️ Level 1 topics

| # | Topic | Problems | Start here |
|---|-------|----------|------------|
| 00 | Foundations: Big-O and the Java Toolkit | 3 | [concept](topics/00-foundations/concept.md) · [patterns](topics/00-foundations/patterns.md) · [problems](topics/00-foundations/README.md) |
| 01 | Arrays & Hashing | 6 | [concept](topics/01-arrays-and-hashing/concept.md) · [patterns](topics/01-arrays-and-hashing/patterns.md) · [problems](topics/01-arrays-and-hashing/README.md) |
| 02 | Strings | 5 | [concept](topics/02-strings/concept.md) · [patterns](topics/02-strings/patterns.md) · [problems](topics/02-strings/README.md) |
| 03 | Two Pointers | 6 | [concept](topics/03-two-pointers/concept.md) · [patterns](topics/03-two-pointers/patterns.md) · [problems](topics/03-two-pointers/README.md) |
| 04 | Sliding Window | 4 | [concept](topics/04-sliding-window/concept.md) · [patterns](topics/04-sliding-window/patterns.md) · [problems](topics/04-sliding-window/README.md) |
| 05 | Prefix Sum | 4 | [concept](topics/05-prefix-sum/concept.md) · [patterns](topics/05-prefix-sum/patterns.md) · [problems](topics/05-prefix-sum/README.md) |
| 06 | Matrix (2-D Arrays) | 4 | [concept](topics/06-matrix/concept.md) · [patterns](topics/06-matrix/patterns.md) · [problems](topics/06-matrix/README.md) |
| 07 | Math & Number Tricks | 4 | [concept](topics/07-math/concept.md) · [patterns](topics/07-math/patterns.md) · [problems](topics/07-math/README.md) |
| 08 | Bit Manipulation | 6 | [concept](topics/08-bit-manipulation/concept.md) · [patterns](topics/08-bit-manipulation/patterns.md) · [problems](topics/08-bit-manipulation/README.md) |
| 09 | Recursion | 3 | [concept](topics/09-recursion/concept.md) · [patterns](topics/09-recursion/patterns.md) · [problems](topics/09-recursion/README.md) |
| 10 | Sorting | 4 | [concept](topics/10-sorting/concept.md) · [patterns](topics/10-sorting/patterns.md) · [problems](topics/10-sorting/README.md) |
| 11 | Binary Search | 6 | [concept](topics/11-binary-search/concept.md) · [patterns](topics/11-binary-search/patterns.md) · [problems](topics/11-binary-search/README.md) |
| 12 | Linked List | 8 | [concept](topics/12-linked-list/concept.md) · [patterns](topics/12-linked-list/patterns.md) · [problems](topics/12-linked-list/README.md) |
| 13 | Stack | 6 | [concept](topics/13-stack/concept.md) · [patterns](topics/13-stack/patterns.md) · [problems](topics/13-stack/README.md) |
| 14 | Queue & Deque | 4 | [concept](topics/14-queue-and-deque/concept.md) · [patterns](topics/14-queue-and-deque/patterns.md) · [problems](topics/14-queue-and-deque/README.md) |
| 15 | Design (Build a Data Structure) | 3 | [concept](topics/15-design/concept.md) · [patterns](topics/15-design/patterns.md) · [problems](topics/15-design/README.md) |
| 16 | Binary Tree | 9 | [concept](topics/16-binary-tree/concept.md) · [patterns](topics/16-binary-tree/patterns.md) · [problems](topics/16-binary-tree/README.md) |
| 17 | Binary Search Tree (BST) | 5 | [concept](topics/17-binary-search-tree/concept.md) · [patterns](topics/17-binary-search-tree/patterns.md) · [problems](topics/17-binary-search-tree/README.md) |
| 18 | Heap / Priority Queue | 4 | [concept](topics/18-heap-priority-queue/concept.md) · [patterns](topics/18-heap-priority-queue/patterns.md) · [problems](topics/18-heap-priority-queue/README.md) |
| 19 | Greedy | 4 | [concept](topics/19-greedy/concept.md) · [patterns](topics/19-greedy/patterns.md) · [problems](topics/19-greedy/README.md) |
| 20 | Intervals | 3 | [concept](topics/20-intervals/concept.md) · [patterns](topics/20-intervals/patterns.md) · [problems](topics/20-intervals/README.md) |
| 21 | Backtracking | 3 | [concept](topics/21-backtracking/concept.md) · [patterns](topics/21-backtracking/patterns.md) · [problems](topics/21-backtracking/README.md) |
| 22 | Trie (Prefix Tree) | 3 | [concept](topics/22-trie/concept.md) · [patterns](topics/22-trie/patterns.md) · [problems](topics/22-trie/README.md) |
| 23 | Graphs (BFS / DFS) | 4 | [concept](topics/23-graphs/concept.md) · [patterns](topics/23-graphs/patterns.md) · [problems](topics/23-graphs/README.md) |
| 24 | Union-Find (Disjoint Set Union) | 1 | [concept](topics/24-union-find/concept.md) · [patterns](topics/24-union-find/patterns.md) · [problems](topics/24-union-find/README.md) |
| 25 | Dynamic Programming (1-D) | 4 | [concept](topics/25-dynamic-programming-1d/concept.md) · [patterns](topics/25-dynamic-programming-1d/patterns.md) · [problems](topics/25-dynamic-programming-1d/README.md) |

## 🌐 The full path: what each level covers

Every topic and pattern appears in at least one level. Level 1 teaches the concept and the basic patterns; Levels 2 and 3 add the harder patterns on top.

| Area | Level 1 · Concepts + Easy | Level 2 · Medium + patterns | Level 3 · Hard |
|------|---------------------------|-----------------------------|----------------|
| Complexity, Java toolkit | Big-O, input size → target complexity | amortised analysis | - |
| Arrays & Hashing | counting, complement lookup, Boyer-Moore | grouping keys, bucket sort, encode/decode | hashing tricks at scale |
| Strings | frequency arrays, char mapping | string building, parsing | KMP, Rabin-Karp, Z-function, Manacher |
| Two Pointers | opposite ends, read/write, merge | 3Sum/kSum, partitioning (Dutch flag) | trapping water variants |
| Sliding Window | fixed size, window + set | variable size, "at most K", counts | "exactly K", min window, monotonic deque |
| Prefix Sum | running sums, range query, pivot | prefix + hashmap, 2-D prefix, difference arrays | prefix + sorted structures |
| Matrix | traversal, transpose, staircase search | spiral, rotate, set zeroes, simulation | - |
| Math | digits, cycles, base conversion | GCD/LCM, primes (sieve), fast power | combinatorics, modular inverse, geometry |
| Bit Manipulation | XOR tricks, counting bits, masks | subsets via masks, bit tricks | bitmask DP, XOR trie |
| Recursion | base case, call stack, memo intro | divide and conquer | - |
| Sorting | bubble/selection/insertion/merge/quick/counting | custom comparators, quickselect, cyclic sort | merge-sort counting (inversions) |
| Binary Search | exact match, lower bound, on answer (basic) | rotated arrays, search on answer | median of two arrays, hard on-answer |
| Linked List | traversal, dummy node, reverse, fast/slow | reorder, add numbers, LRU, copy random list | reverse k-group, merge k lists |
| Stack | matching, simulation, monotonic (intro) | monotonic stack, expression evaluation | largest rectangle, max rectangle |
| Queue / Deque | FIFO, circular buffer, simulation | BFS layers, monotonic deque | sliding window max, shortest subarray ≥ K |
| Design | hash set/map from scratch | LRU, min stack, iterators, time map | LFU, rate limiter, file system |
| Binary Tree | DFS/BFS traversals, height, symmetric | views, LCA, construct, serialize | max path sum, cameras, tree DP |
| BST | search, in-order sorted, build balanced | validate, kth smallest, delete, successor | recover BST, order statistics |
| Heap | top-K, simulation | k-way merge, two heaps, scheduling | median stream, IPO, smallest range |
| Greedy | sort then pick, simulation | jump game, gas station, partition labels | hard scheduling, exchange arguments |
| Intervals | overlap test, merging ranges | merge/insert, meeting rooms, sweep line | skyline, employee free time |
| Backtracking | subset/decision tree basics | subsets, permutations, combinations, word search | N-Queens, Sudoku, expression operators |
| Trie | prefix check | implement, wildcard search, word search II | XOR trie, palindrome pairs |
| Graphs | adjacency list, degree, BFS/DFS, flood fill | islands, clone, topological sort, bipartite | bridges/articulation (Tarjan), SCC, Euler path |
| Union-Find | DSU basics, connectivity | components, redundant connection, accounts merge | DSU with rollback/weights |
| Shortest paths / MST | - (concept preview in graphs) | Dijkstra, 0-1 BFS, Prim, Kruskal | Bellman-Ford with K stops, Floyd-Warshall, A* |
| Dynamic Programming | 1-D DP, memo vs tabulation | 2-D DP, knapsack, LIS, LCS, grids, DP on strings | interval, bitmask, digit DP, state machines, tree DP |
| Segment / Fenwick tree | - | - (prefix sums cover Level 2) | range queries with updates, lazy propagation |
| Game theory | - | - | minimax, Nim |

## 🔎 How to recognise the pattern (keep this handy)

```mermaid
flowchart TD
    A[Read the problem] --> B{Input sorted<br/>or can you sort it?}
    B -- yes --> B1[Binary search / Two pointers]
    B -- no --> C{Contiguous subarray<br/>or substring?}
    C -- yes --> C1[Sliding window / Prefix sum]
    C -- no --> D{Need fast lookup<br/>or counting?}
    D -- yes --> D1[HashMap / HashSet / count array]
    D -- no --> E{Tree or graph?}
    E -- tree --> E1[DFS recursion / BFS by level]
    E -- graph --> E2[BFS shortest path / DFS / Union-Find]
    E -- no --> F{Top K, min or max<br/>repeatedly?}
    F -- yes --> F1[Heap]
    F -- no --> G{All combinations<br/>or arrangements?}
    G -- yes --> G1[Backtracking]
    G -- no --> H{Optimal value with<br/>overlapping subproblems?}
    H -- yes --> H1[Dynamic programming]
    H -- no --> I[Greedy / Simulation / Math]
```

## 🧑‍💻 Interview framework (use it on every problem)

1. **Clarify:** inputs, sizes, ranges, duplicates, negatives, empty input, expected output format.
2. **Examples:** walk through one normal case and one edge case by hand.
3. **Brute force first:** say it and its complexity out loud.
4. **Optimise:** what's repeated work? Which data structure removes it?
5. **Code:** clean names, small helper methods.
6. **Test:** dry-run your code on the example, then on edge cases.
7. **Complexity:** time and space, and *why*.

## 📤 Putting this on GitHub

```bash
cd dsa-level-1-concepts-and-easy
git init
git add .
git commit -m "Level 1: concepts + easy"
git branch -M main
git remote add origin https://github.com/<your-username>/dsa-level-1-concepts-and-easy.git
git push -u origin main
```

A GitHub Action (`.github/workflows/compile.yml`) checks on every push that all files still compile. It doesn't run the tests, so unsolved problems won't turn your repo red. Commit after each problem with messages like `solve: two-sum (O(n) hashmap)`; your commit history then doubles as a prep log.

---
Problem statements are written in our own words; use the LeetCode links for the official versions.
