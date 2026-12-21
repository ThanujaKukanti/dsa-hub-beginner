# Last Stone Weight

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1046 Last Stone Weight](https://leetcode.com/problems/last-stone-weight/) &nbsp;·&nbsp; **Topic:** Heap / Priority Queue

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-kth-largest-element-in-a-stream/README.md)

## Problem

You have stones with weights `stones[i]`. Each turn, pick the **two heaviest** stones `x <= y` and smash them:
- if `x == y`, both are destroyed,
- otherwise `x` is destroyed and `y` becomes `y - x`.

At the end at most one stone is left. Return its weight, or `0` if none remain.

**Example 1**
```
Input:  stones = [2,7,4,1,8,1]
Output: 1
8,7 → 1   stones [2,4,1,1,1]
4,2 → 2   stones [2,1,1,1]
2,1 → 1   stones [1,1,1]
1,1 → 0   stones [1]
```

**Example 2**
```
Input:  stones = [1]
Output: 1
```

**Constraints:** `1 <= stones.length <= 30`, `1 <= stones[i] <= 1000`

## Your task

1. Open [`LastStoneWeight.java`](LastStoneWeight.java) and write your code where it says `TODO`.
2. Run it from this folder: `java LastStoneWeight.java` (or `./judge.sh LastStoneWeight` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

You repeatedly need the two largest values, and you add new values. Which structure gives the max quickly after inserts?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

A max-heap: `new PriorityQueue<>(Collections.reverseOrder())`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Simulation with a max-heap.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Naive:** sort, smash the two largest, re-sort → O(n² log n). Fine for n = 30, but not the point.

**Max-heap**
```
heap = max-heap of all stones
while heap.size() > 1:
    y = poll(); x = poll()
    if y != x: offer(y - x)
return heap.isEmpty() ? 0 : heap.peek()
```

**Complexity:** each round removes at least one stone → at most n rounds × O(log n) → **O(n log n)**. Space **O(n)**.

**Follow-up (Level 2, DP):** *Last Stone Weight II* lets you choose **any** two stones and asks for the minimum possible result. That turns into partitioning the stones into two groups with sums as close as possible: a 0/1 knapsack problem.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class LastStoneWeight {

    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int s : stones) heap.offer(s);
        while (heap.size() > 1) {
            int y = heap.poll(), x = heap.poll();
            if (y != x) heap.offer(y - x);
        }
        return heap.isEmpty() ? 0 : heap.peek();
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [2,7,4,1,8,1]
2. example 2: [1]
3. all destroyed [3,3]
4. [10,4,2,10]
5. [1,3]

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-kth-largest-element-in-a-stream/README.md)
