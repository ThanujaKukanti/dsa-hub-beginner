# 13 · Stack — Concept

A stack is **Last In, First Out (LIFO)**, like a pile of plates: you can only add or remove at the **top**.

```
push(1) push(2) push(3)        pop() → 3        peek() → 2

   │ 3 │ ← top                    │   │
   │ 2 │                          │ 2 │ ← top
   │ 1 │                          │ 1 │
   └───┘                          └───┘
```

All core operations are **O(1)**: `push`, `pop`, `peek`, `isEmpty`, `size`.

---

## Stacks in Java

```java
Deque<Integer> stack = new ArrayDeque<>();   // ✅ recommended
stack.push(1);          // add to top
stack.peek();           // look at top (null if empty)
stack.pop();            // remove top (throws if empty!)
stack.isEmpty();
```
> Avoid the old `java.util.Stack` class: it's synchronized (slower) and extends `Vector`. Interviewers notice.

## Basic implementation: stack with an array

```java
class IntStack {
    private int[] data = new int[8];
    private int size = 0;

    void push(int x) {
        if (size == data.length) data = java.util.Arrays.copyOf(data, size * 2);   // grow
        data[size++] = x;
    }
    int pop() {
        if (size == 0) throw new RuntimeException("empty stack");
        return data[--size];
    }
    int peek() { return data[size - 1]; }
    boolean isEmpty() { return size == 0; }
}
```
(A linked-list version pushes and pops at the head. Both are O(1).)

## Why stacks show up everywhere

| Situation | Why LIFO fits |
|---|---|
| matching brackets `([]{})` | the **most recent** unclosed bracket must close first |
| undo / backspace | undo the **latest** action |
| function calls, recursion | the call stack (topic 09) |
| expression evaluation (RPN, calculators) | operands wait until their operator arrives |
| DFS (iterative) | explore the newest branch first |
| "next greater element" | a **monotonic stack** keeps unresolved items |

## The monotonic stack (preview of a key pattern)

Keep the stack **always sorted** (e.g. decreasing from bottom to top). When a new element breaks the order, pop. **Each popped element has just found its "next greater" element.**

```
nums: 2  1  2  4  3
i=0  push 2           stack [2]
i=1  push 1           stack [2,1]
i=2  2 > 1 → pop 1 (next greater of 1 is 2); 2 > 2? no → push 2     stack [2,2]
i=3  4 > 2 → pop, 4 > 2 → pop (both get 4); push 4                    stack [4]
i=4  push 3           stack [4,3]   → 4 and 3 never get popped: no greater element (-1)
```
Each element is pushed once and popped at most once → **O(n)** total.

## Two stacks make a queue (and vice versa)

```
push → [in]            pop ← [out]
when out is empty, move everything from in to out → the order flips → FIFO
```
Each element moves at most once, so every operation is **amortised O(1)**.

---

Next: [patterns.md](patterns.md)
