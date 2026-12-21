# 14 · Queue & Deque — Patterns & Cheat Sheet

**Signals:** "in order of arrival", "first come first served", "line / round robin", "recent requests within a time window", "level by level", "shortest number of steps".

---

## Pattern 1 · Stack from a queue (rotate after push)

To make the newest element come out first, after `offer(x)` rotate the older `size − 1` elements behind it:
```
queue: [1, 2]  push 3 → [1, 2, 3] → rotate 2 → [3, 1, 2]   front = 3 = top of the stack
```
Problems: *Implement Stack using Queues*.

## Pattern 2 · Sliding time window with a queue

Keep timestamps in order; drop from the front everything older than `t − window`.
```
ping(1)    [1]
ping(100)  [1, 100]
ping(3001) [1, 100, 3001]          window [1, 3001]
ping(3002) drop 1 → [100, 3001, 3002]   window [2, 3002]
```
Problems: *Number of Recent Calls*. Level 2: *Design Hit Counter*, rate limiters.

## Pattern 3 · Round-robin simulation… and its shortcut

Simulate the line with a queue (serve front, re-join at the back), **or** find a formula by asking "how many times does each person get served before X finishes?".
```
tickets = [2,3,2], k = 2
person i before k: served min(t[i], t[k]) times
person i after k:  served min(t[i], t[k] − 1) times    (k leaves before they get their last turn)
```
Problems: *Time Needed to Buy Tickets*.

## Pattern 4 · Queue simulation that ends when nobody can make progress

Process the front; if it can't be served, move it to the back. When a full round passes with no progress, stop. **Counting** often replaces the simulation:
```
students: prefer 0 or 1 (any order, they rotate)     sandwiches: a stack, fixed order
count0, count1 of students; go through sandwiches: if someone still wants it, serve; else stop
```
Problems: *Number of Students Unable to Eat Lunch*.

## Pattern 5 · BFS (layers)

The queue holds the "frontier". Used for shortest paths in unweighted graphs and level-order traversal: topics 16 and 23, and much of Level 2.

## Coming in Level 2 / 3

- Design Circular Queue / Deque, Moving Average from Data Stream
- BFS everywhere: Rotting Oranges, Walls and Gates, Open the Lock, Word Ladder
- Dota2 Senate, Task Scheduler (queue + heap)
- Sliding Window Maximum (monotonic deque), Shortest Subarray with Sum ≥ K (Level 3)

## Cheat sheet

| Need | Java |
|---|---|
| FIFO queue | `Queue<T> q = new ArrayDeque<>(); offer / poll / peek` |
| both ends | `Deque<T> d = new ArrayDeque<>(); offerFirst/Last, pollFirst/Last` |
| stack | `Deque<T> s = new ArrayDeque<>(); push / pop / peek` |
| process by priority | `PriorityQueue` (topic 18) |
| level-by-level BFS | `for (int i = q.size(); i > 0; i--)` |

**Common bugs:** calling `q.size()` inside the loop condition while adding to the queue (capture it first) · `remove()`/`element()` throw on empty, `poll()`/`peek()` return null · `ArrayDeque` rejects `null`.
