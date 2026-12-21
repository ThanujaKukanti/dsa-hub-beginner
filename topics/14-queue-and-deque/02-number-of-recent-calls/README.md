# Number of Recent Calls

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#933 Number of Recent Calls](https://leetcode.com/problems/number-of-recent-calls/) &nbsp;·&nbsp; **Topic:** Queue & Deque

[← Previous](../01-implement-stack-using-queues/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-time-needed-to-buy-tickets/README.md)

## Problem

Implement `RecentCounter`, which counts recent requests within a time window:
- `RecentCounter()` starts with zero requests.
- `int ping(int t)` adds a request at time `t` (milliseconds) and returns the number of requests in the **inclusive** range `[t - 3000, t]`, including this one.

Every call uses a **strictly larger** `t` than the previous call.

**Example**
```
ping(1);     // [1]                → 1
ping(100);   // [1,100]            → 2
ping(3001);  // [1,100,3001]       → 3   (range [1,3001])
ping(3002);  // [100,3001,3002]    → 3   (range [2,3002], 1 dropped)
```

**Constraints:** `1 <= t <= 10^9`, at most `10^4` calls.

*(In this file, `RecentCounter` is a nested class. Paste only that class into LeetCode.)*

## Your task

1. Open [`NumberOfRecentCalls.java`](NumberOfRecentCalls.java) and write your code where it says `TODO`.
2. Run it from this folder: `java NumberOfRecentCalls.java` (or `./judge.sh NumberOfRecentCalls` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Requests arrive in increasing time order, and old ones never become relevant again.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Keep the times in a queue. On each ping, add `t`, then remove from the front while `front < t - 3000`. The answer is the queue size.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Sliding time window with a queue.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
ping(t):
    q.offer(t)
    while q.peek() < t - 3000: q.poll()
    return q.size()
```
Because times only increase, anything that falls out of the window will never come back in, so dropping it permanently is safe.

**Complexity:** each time is added once and removed at most once → **amortised O(1)** per ping. Space **O(W)**, the number of requests inside one 3000 ms window.

**Alternative:** store all times in a list and binary-search `t − 3000`: O(log n) per call, but memory grows forever.

**System-design tie-in:** this is the "sliding log" rate limiter. At high traffic you'd switch to fixed buckets per time slot, a classic SDE-2 discussion.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class NumberOfRecentCalls {

    static class RecentCounter {
        private final Queue<Integer> q = new ArrayDeque<>();

        public RecentCounter() {
        }

        public int ping(int t) {
            q.offer(t);
            while (q.peek() < t - 3000) q.poll();
            return q.size();
        }
    }
}
```

</details>

<details>
<summary><b>🧪 What the 4 tests check</b></summary>

1. example sequence 1,100,3001,3002
2. window boundary is inclusive (t-3000)
3. far apart pings
4. [perf] 200000 pings 1 ms apart

</details>

---

[← Previous](../01-implement-stack-using-queues/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-time-needed-to-buy-tickets/README.md)
