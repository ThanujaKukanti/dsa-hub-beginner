# 18 · Heap / Priority Queue — Concept

A **heap** gives you the **smallest** (min-heap) or **largest** (max-heap) element in O(1), and lets you insert or remove in **O(log n)**. Java's `PriorityQueue` is a binary min-heap.

---

## Shape and order

A binary heap is a **complete binary tree** (every level full except the last, filled left to right) with the **heap property**: every parent ≤ its children (min-heap).

```
            1                 index:  0  1  2  3  4  5  6
          /   \               array: [1, 3, 2, 7, 4, 5, 9]
         3     2
        / \   / \             parent(i) = (i - 1) / 2
       7   4 5   9            left(i)   = 2i + 1
                              right(i)  = 2i + 2
```
Being complete is what lets us store it in a plain **array**, with no pointers.

> A heap is **not** sorted. Only the root is guaranteed to be the minimum; siblings have no order.

## Operations

| Operation | Cost | How |
|---|---|---|
| `peek()` min | O(1) | `a[0]` |
| `offer(x)` | O(log n) | add at the end, **sift up** |
| `poll()` min | O(log n) | move the last element to the root, **sift down** |
| build from n items | **O(n)** | heapify bottom-up (cleverer than n inserts) |
| `remove(x)` arbitrary | O(n) | linear search, then fix |
| `contains(x)` | O(n) | not what heaps are for |

### Sift up (after insert 0)
```
        1                 1                 0
      /   \             /   \             /   \
     3     2    →      3     0     →     3     1
    / \   / \         / \   / \         / \   / \
   7   4 5   9       7   4 5   9       7   4 5   9
              \             ↑ 0 < 2 swap        ↑ 0 < 1 swap → done (root)
               0
```

### Sift down (after poll)
```
remove root 1, move the last element (9) to the root, then swap it with its SMALLER child until in place
```

## Basic implementation: min-heap from scratch

```java
class MinHeap {
    private int[] a = new int[16];
    private int size = 0;

    void offer(int x) {
        if (size == a.length) a = java.util.Arrays.copyOf(a, size * 2);
        a[size] = x;
        int i = size++;
        while (i > 0 && a[(i - 1) / 2] > a[i]) {          // sift up
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    int poll() {
        int min = a[0];
        a[0] = a[--size];
        int i = 0;
        while (true) {                                    // sift down
            int l = 2 * i + 1, r = l + 1, smallest = i;
            if (l < size && a[l] < a[smallest]) smallest = l;
            if (r < size && a[r] < a[smallest]) smallest = r;
            if (smallest == i) break;
            swap(i, smallest);
            i = smallest;
        }
        return min;
    }

    int peek() { return a[0]; }
    int size() { return size; }
    private void swap(int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
}
```

## PriorityQueue in Java

```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
PriorityQueue<int[]> byFirst = new PriorityQueue<>((x, y) -> Integer.compare(x[0], y[0]));
PriorityQueue<int[]> byTwoKeys = new PriorityQueue<>((x, y) ->
        x[0] != y[0] ? Integer.compare(x[0], y[0]) : Integer.compare(x[1], y[1]));

pq.offer(x); pq.peek(); pq.poll(); pq.size(); pq.isEmpty();
```
> ⚠️ Iterating over a `PriorityQueue` (for-each, `toString`) is **not** in sorted order. Only `poll()` returns elements in order.

## Heap sort (by-product)

Build a max-heap, then repeatedly swap the root to the end and sift down: O(n log n) time, O(1) extra space, not stable.

## When to reach for a heap

- "**k** largest / smallest / closest / most frequent"
- "repeatedly take the best (min/max) item, then add new items"
- merging **k sorted** lists/streams
- scheduling by earliest time or highest priority
- running median (two heaps)

---

Next: [patterns.md](patterns.md)
