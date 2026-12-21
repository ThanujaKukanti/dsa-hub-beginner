# Implement Queue using Stacks

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#232 Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) &nbsp;·&nbsp; **Topic:** Stack

[← Previous](../04-backspace-string-compare/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-next-greater-element-i/README.md)

## Problem

Implement a first-in-first-out (FIFO) queue using **only two stacks**. The class `MyQueue` supports:
- `void push(int x)`: push x to the back of the queue,
- `int pop()`: remove and return the front element,
- `int peek()`: return the front element,
- `boolean empty()`: whether the queue is empty.

Use only standard stack operations (push to top, peek/pop from top, size, isEmpty). All calls to `pop`/`peek` are valid.

**Example**
```
MyQueue q = new MyQueue();
q.push(1); q.push(2);
q.peek();   // 1
q.pop();    // 1
q.empty();  // false
```

**Constraints:** `1 <= x <= 9`, at most 100 calls.

**Follow-up:** make each operation **amortised O(1)**.

*(In this file, `MyQueue` is a nested class. Paste only that class into LeetCode.)*

## Your task

1. Open [`QueueUsingStacks.java`](QueueUsingStacks.java) and write your code where it says `TODO`.
2. Run it from this folder: `java QueueUsingStacks.java` (or `./judge.sh QueueUsingStacks` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Pouring one stack into another reverses the order. Reversed LIFO is FIFO.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Push onto `in`. For pop/peek, use `out`; only when `out` is empty, move **everything** from `in` to `out`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Two stacks → queue** (amortised O(1) transfer).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Idea**
```
push 1,2,3 →  in: [1,2,3] (3 on top)     out: []
pop        →  out empty → move all: out: [3,2,1] (1 on top) → pop 1
push 4     →  in: [4]                    out: [3,2] (2 on top)
pop        →  out not empty → pop 2      (don't move 4 yet!)
```

**Why amortised O(1)?** Each element is pushed onto `in` once, moved to `out` once and popped once: at most 3 stack operations per element over its lifetime, even though a single pop can occasionally cost O(n).

**Common mistake:** moving elements back and forth on every operation (O(n) each). Or moving from `in` to `out` while `out` still has elements, which breaks the order.

**Complexity:** push **O(1)**; pop/peek **amortised O(1)** (worst case O(n)); Space **O(n)**.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class QueueUsingStacks {

    static class MyQueue {
        private final Deque<Integer> in = new ArrayDeque<>();
        private final Deque<Integer> out = new ArrayDeque<>();

        private void shift() {
            if (out.isEmpty()) {
                while (!in.isEmpty()) out.push(in.pop());
            }
        }

        public MyQueue() {
        }

        public void push(int x) {
            in.push(x);
        }

        public int pop() {
            shift();
            return out.pop();
        }

        public int peek() {
            shift();
            return out.peek();
        }

        public boolean empty() {
            return in.isEmpty() && out.isEmpty();
        }
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example: push 1,2; peek; pop; empty
2. FIFO order with interleaved pushes
3. empty() on a new queue
4. empty after all pops
5. [perf] 300000 mixed operations (needs amortised O(1))

</details>

---

[← Previous](../04-backspace-string-compare/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-next-greater-element-i/README.md)
