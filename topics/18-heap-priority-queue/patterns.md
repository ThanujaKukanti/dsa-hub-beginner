# 18 · Heap — Patterns & Cheat Sheet

**Signals:** "k-th largest/smallest", "top k", "k closest", "repeatedly take the largest/smallest", "merge k sorted", "schedule", "median of a stream".

```mermaid
flowchart TD
    A{Heap problem} --> B[Repeatedly take best,<br/>push results back]
    A --> C[Keep only the top k]
    A --> D[Order by a custom key]
    A --> E[Merge k sorted sources]
    B --> B1[Max-heap simulation:<br/>Last Stone Weight]
    C --> C1[Min-heap of size k:<br/>Kth Largest in a Stream]
    D --> D1[Comparator on a pair:<br/>K Weakest Rows, Relative Ranks]
    E --> E1[Level 2/3: Merge k Lists]
```

---

## Pattern 1 · Simulation with a max-heap

Take the two largest, combine, push the result back. Each round is O(log n).
```
stones [2,7,4,1,8,1] → smash 8,7 → push 1 → smash 4,2 → push 2 → smash 2,1 → push 1 → ... → 1
```
Problems: *Last Stone Weight*.

## Pattern 2 · Top-k with a **min**-heap of size k

To keep the **k largest**, use a **min**-heap: its root is the smallest of the top k, i.e. the k-th largest. When the size exceeds k, poll the root.
```
k = 3, stream 4 5 8 2 3 → heap {4,5,8} → add 2 → {2,4,5,8} → poll 2 → {4,5,8} → kth largest = 4
```
| Approach | Time |
|---|---|
| sort everything | O(n log n) |
| **min-heap of size k** | **O(n log k)** |
| quickselect (Level 2) | O(n) average |

Problems: *Kth Largest Element in a Stream*. Level 2: *Kth Largest Element in an Array*, *Top K Frequent*, *K Closest Points*.

## Pattern 3 · Heap with a custom comparator (rank by several keys)

Put pairs `{key1, key2}` in the heap; the comparator breaks ties.
```java
new PriorityQueue<int[]>((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
```
Problems: *The K Weakest Rows in a Matrix* (soldiers, then index), *Relative Ranks* (score → position).

## Pattern 4 · Two heaps (Level 3 preview)

Max-heap for the lower half and min-heap for the upper half → the median is at the tops. *Find Median from Data Stream*.

## Pattern 5 · K-way merge (Level 2/3 preview)

Heap holds the current head of each list; pop the smallest, push its successor. *Merge k Sorted Lists*, *Smallest Range Covering k Lists*.

## Cheat sheet

```java
PriorityQueue<Integer> min = new PriorityQueue<>();
PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());
PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
// top-k largest:
for (int x : nums) { min.offer(x); if (min.size() > k) min.poll(); }
// the answer is min.peek()
```

| Want | Heap type |
|---|---|
| k largest | min-heap of size k |
| k smallest | max-heap of size k |
| repeatedly the largest | max-heap |
| repeatedly the earliest | min-heap by time |

**Common bugs:** comparator `a - b` overflow · assuming iteration order is sorted · using a max-heap for "k largest" (it works but costs O(n log n) instead of O(n log k)).
