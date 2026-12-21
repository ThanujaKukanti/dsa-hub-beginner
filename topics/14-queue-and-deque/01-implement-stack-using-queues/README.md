# Implement Stack using Queues

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#225 Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/) &nbsp;·&nbsp; **Topic:** Queue & Deque

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-number-of-recent-calls/README.md)

## Problem

Implement a last-in-first-out (LIFO) stack using **only queues**. The class `MyStack` supports `push(x)`, `pop()`, `top()` and `empty()`.

Use only standard queue operations: push to back, peek/pop from front, size, isEmpty. All calls to `pop`/`top` are valid.

**Example**
```
MyStack s = new MyStack();
s.push(1); s.push(2);
s.top();    // 2
s.pop();    // 2
s.empty();  // false
```

**Constraints:** `1 <= x <= 9`, at most 100 calls.

**Follow-up:** can you do it with **one** queue?

*(In this file, `MyStack` is a nested class. Paste only that class into LeetCode.)*

## Your task

1. Open [`StackUsingQueues.java`](StackUsingQueues.java) and write your code where it says `TODO`.
2. Run it from this folder: `java StackUsingQueues.java` (or `./judge.sh StackUsingQueues` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

After you add the new element at the back, how can you bring it to the front using only queue operations?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

One queue: `offer(x)`, then repeat `size - 1` times: `offer(poll())`. The newest element is now at the front.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Stack from a queue: rotate after push.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**One-queue idea**

Keep the queue ordered newest-first. After `offer(x)`, rotate all the older elements behind x:
```
push 1:  [1]
push 2:  [1, 2] → rotate 1 → [2, 1]
push 3:  [2, 1, 3] → rotate 2 → [3, 2, 1]
pop  → poll() = 3,   top → peek() = 2
```

**Complexity**
| op | cost |
|---|---|
| push | **O(n)** (rotation) |
| pop / top / empty | **O(1)** |

**The other trade-off:** keep push O(1) and make pop O(n): move n−1 elements to a second queue, take the last one, then swap the queues. Which to choose depends on whether pushes or pops are more frequent, which is a good thing to discuss with the interviewer.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class StackUsingQueues {

    static class MyStack {
        private final Queue<Integer> q = new ArrayDeque<>();

        public MyStack() {
        }

        public void push(int x) {
            q.offer(x);
            for (int i = 1; i < q.size(); i++) q.offer(q.poll());
        }

        public int pop() {
            return q.poll();
        }

        public int top() {
            return q.peek();
        }

        public boolean empty() {
            return q.isEmpty();
        }
    }
}
```

</details>

<details>
<summary><b>🧪 What the 4 tests check</b></summary>

1. example: push 1,2; top; pop; empty
2. LIFO order with interleaving
3. new stack is empty
4. empty after popping everything

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-number-of-recent-calls/README.md)
