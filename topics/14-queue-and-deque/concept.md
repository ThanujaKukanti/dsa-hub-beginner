# 14 · Queue & Deque — Concept

A queue is **First In, First Out (FIFO)**, like a line at a ticket counter: join at the **back**, leave from the **front**.

```
enqueue →  [ 4 | 3 | 2 | 1 ]  → dequeue
            back          front
```

A **deque** (double-ended queue) allows adding and removing at **both** ends.

---

## Queues in Java

```java
Queue<Integer> q = new ArrayDeque<>();    // ✅ fastest general-purpose queue
q.offer(x);      // add to back            (add() throws when capacity-limited; offer() returns false)
q.poll();        // remove front, null if empty
q.peek();        // look at front, null if empty
q.isEmpty(); q.size();

Deque<Integer> dq = new ArrayDeque<>();
dq.offerFirst(x); dq.offerLast(x);
dq.pollFirst();   dq.pollLast();
dq.peekFirst();   dq.peekLast();
```
`ArrayDeque` can't hold `null`. `LinkedList` also implements `Queue`/`Deque`, but it's slower (one node object per element).

## Basic implementation: circular array queue (ring buffer)

A plain array queue wastes the space at the front after dequeues. A ring buffer wraps around with modulo:

```
capacity 5, after offer 1..4 and poll twice:

index:  0   1   2   3   4
      [ _ | _ | 3 | 4 | _ ]        head = 2, size = 2
                ↑head    ↑ next write = (head + size) % 5 = 4

offer 5, 6 →   [ 6 | _ | 3 | 4 | 5 ]   the write position wrapped around to index 0
```

```java
class RingQueue {
    private final int[] data;
    private int head = 0, size = 0;
    RingQueue(int capacity) { data = new int[capacity]; }

    boolean offer(int x) {
        if (size == data.length) return false;                 // full
        data[(head + size) % data.length] = x;
        size++;
        return true;
    }
    Integer poll() {
        if (size == 0) return null;
        int x = data[head];
        head = (head + 1) % data.length;
        size--;
        return x;
    }
    Integer peek() { return size == 0 ? null : data[head]; }
}
```
(This is LeetCode 622 *Design Circular Queue*.)

## Where queues are used

| Use | Why FIFO |
|---|---|
| **BFS** on trees and graphs | process nodes in the order discovered → level by level (topics 16, 23) |
| simulations (ticket lines, round-robin) | people are served in order, maybe re-join at the back |
| sliding window of recent events | old events leave from the front (Number of Recent Calls) |
| producer / consumer, task scheduling | first submitted, first processed |

## BFS preview

```java
Queue<Node> q = new ArrayDeque<>();
q.offer(start);
while (!q.isEmpty()) {
    int levelSize = q.size();              // all nodes of the current level
    for (int i = 0; i < levelSize; i++) {
        Node cur = q.poll();
        for (Node nb : neighbours(cur)) q.offer(nb);
    }
    // one level finished
}
```

## Priority queue ≠ queue

`PriorityQueue` removes the **smallest** element first, not the oldest. It's a heap (topic 18).

## Monotonic deque (Level 3 preview)

A deque kept in sorted order gives the max/min of a sliding window in O(1) amortised (*Sliding Window Maximum*).

---

Next: [patterns.md](patterns.md)
