# 13 · Stack — Patterns & Cheat Sheet

**Signals:** brackets, "valid", "nested", "undo", "backspace", "remove adjacent", "evaluate expression", "next greater / smaller", "most recent".

```mermaid
flowchart TD
    A{Stack problem?} --> B[Matching pairs / nesting]
    A --> C[Simulate operations on history]
    A --> D[Cancel adjacent items]
    A --> E[Next greater / smaller]
    A --> F[Build another structure]
    B --> B1[Valid Parentheses]
    C --> C1[Baseball Game, Backspace Compare]
    D --> D1[Remove Adjacent Duplicates]
    E --> E1[Monotonic stack: Next Greater Element I]
    F --> F1[Queue using Stacks]
```

---

## Pattern 1 · Matching pairs

Push openers; on a closer, the top must be its matching opener.
```
"( [ ] { } )"
push ( → push [ → ] matches [ pop → push { → } matches { pop → ) matches ( pop → empty ✓
```
**Trick:** push the *expected closer* instead of the opener: on `(` push `)`. Then a closer must equal `pop()`.

## Pattern 2 · Simulate a history of operations

Each record depends on the most recent ones (`+` = sum of last two, `D` = double the last, `C` = cancel the last). The stack *is* the history.
Problems: *Baseball Game*.

## Pattern 3 · Cancel adjacent pairs (stack as the result string)

```
"abbaca":  a → ab → a (b cancels b) → (empty: a cancels a) → c → ca
```
Use a `StringBuilder` as the stack: `sb.charAt(len-1)` is peek, `deleteCharAt(len-1)` is pop.
Problems: *Remove All Adjacent Duplicates In String*, *Backspace String Compare* (`#` pops).

**O(1)-space bonus (backspace):** scan both strings from the **end** with a skip counter.

## Pattern 4 · Monotonic stack: next greater element

```java
Deque<Integer> st = new ArrayDeque<>();          // values (or indices) waiting for an answer
for (int x : nums) {
    while (!st.isEmpty() && st.peek() < x) nextGreater.put(st.pop(), x);
    st.push(x);
}
// what's left in the stack has no greater element → -1
```
| Want | Stack keeps | Pop when |
|---|---|---|
| next greater | decreasing | `top < x` |
| next smaller | increasing | `top > x` |
| previous greater | decreasing (read top **before** pushing) | `top <= x` |

Problems: *Next Greater Element I*. Level 2: *Daily Temperatures*, *Online Stock Span*. Level 3: *Largest Rectangle in Histogram*.

## Pattern 5 · Two stacks → queue

`in` for pushes, `out` for pops; refill `out` only when it's empty. Amortised O(1).
Problems: *Implement Queue using Stacks*.

## Coming in Level 2 / 3

- Min Stack (second stack of minimums), Evaluate Reverse Polish Notation
- Decode String (`3[a2[c]]`), Simplify Path, Asteroid Collision
- Daily Temperatures, Car Fleet, Online Stock Span (monotonic)
- Basic Calculator I/II (operator precedence with stacks)
- Largest Rectangle in Histogram, Maximal Rectangle, Trapping Rain Water (Level 3)

## Cheat sheet

```java
Deque<Integer> st = new ArrayDeque<>();
st.push(x); st.pop(); st.peek(); st.isEmpty();
// StringBuilder as a char stack:
sb.append(c); sb.charAt(sb.length() - 1); sb.deleteCharAt(sb.length() - 1);
```

**Common bugs:** popping an empty stack (check `isEmpty()` first) · forgetting to check the stack is empty at the **end** (unclosed brackets) · using `java.util.Stack`.
