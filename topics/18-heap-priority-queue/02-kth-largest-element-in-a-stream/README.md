# Kth Largest Element in a Stream

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#703 Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) &nbsp;·&nbsp; **Topic:** Heap / Priority Queue

[← Previous](../01-last-stone-weight/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-the-k-weakest-rows-in-a-matrix/README.md)

## Problem

Design a class that finds the **k-th largest** element in a stream (k-th largest in sorted order, not k-th distinct).

Implement `KthLargest`:
- `KthLargest(int k, int[] nums)` initialises with `k` and the initial numbers.
- `int add(int val)` appends `val` to the stream and returns the current k-th largest element.

**Example**
```
KthLargest kl = new KthLargest(3, [4, 5, 8, 2]);
kl.add(3);   // 4      (stream 2,3,4,5,8)
kl.add(5);   // 5      (2,3,4,5,5,8)
kl.add(10);  // 5      (2,3,4,5,5,8,10)
kl.add(9);   // 8
kl.add(4);   // 8
```

**Constraints:** `1 <= k <= 10^4`, `0 <= nums.length <= 10^4`, up to `10^4` calls to `add`. When `add` is called there are at least k elements.

*(In this file, `KthLargest` is a nested class. Paste only that class into LeetCode.)*

## Your task

1. Open [`KthLargestInStream.java`](KthLargestInStream.java) and write your code where it says `TODO`.
2. Run it from this folder: `java KthLargestInStream.java` (or `./judge.sh KthLargestInStream` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Sorting after every add is O(n log n) per call. You only ever care about the k largest elements seen so far.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Keep a **min-heap of size k**. Its root is the k-th largest. On add: push, and if size > k, poll.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Top-k with a min-heap of size k.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Why a MIN-heap for the LARGEST?** The heap stores exactly the k largest values seen so far. The smallest of them (the root) is, by definition, the k-th largest overall. Anything smaller than the root can never matter again, so we throw it away.

```
k = 3, init [4,5,8,2]:  push all, trimming to 3 → {4,5,8}   root 4
add 3:  {3,4,5,8} → poll 3 → {4,5,8}      → 4
add 5:  {4,5,5,8} → poll 4 → {5,5,8}      → 5
add 10: {5,5,8,10} → poll 5 → {5,8,10}    → 5
add 9:  → {8,9,10}                        → 8
```

**Complexity:** constructor **O(n log k)**, `add` **O(log k)**, Space **O(k)**.

**Edge case:** `nums` can be shorter than k at construction (even empty). The trimming rule (`if size > k poll`) handles it naturally.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class KthLargestInStream {

    static class KthLargest {
        private final int k;
        private final PriorityQueue<Integer> heap = new PriorityQueue<>();

        public KthLargest(int k, int[] nums) {
            this.k = k;
            for (int x : nums) add(x);
        }

        public int add(int val) {
            heap.offer(val);
            if (heap.size() > k) heap.poll();
            return heap.peek();
        }
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example sequence
2. k=1 tracks the max
3. starts with fewer than k numbers
4. duplicates count separately
5. [perf] k=5000, 10^4 initial + 10^4 adds

</details>

---

[← Previous](../01-last-stone-weight/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-the-k-weakest-rows-in-a-matrix/README.md)
