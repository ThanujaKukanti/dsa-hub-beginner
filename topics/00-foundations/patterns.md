# 00 · Foundations — Patterns & Cheat Sheet

The "pattern" here is the **process**: the same steps work on every problem in this repo.

---

## Pattern 1 · The 7-step problem-solving loop

```mermaid
flowchart LR
    A[1 Understand<br/>& clarify] --> B[2 Examples<br/>by hand]
    B --> C[3 Brute force<br/>+ its Big-O]
    C --> D[4 Find the<br/>repeated work]
    D --> E[5 Pick a data<br/>structure to remove it]
    E --> F[6 Code]
    F --> G[7 Test edge cases<br/>+ state complexity]
```

**Questions to ask in step 1:**
- How big can the input get? (→ target complexity, see concept.md)
- Can values be negative? Zero? Duplicates?
- Can the input be empty or a single element?
- Is the input sorted? Can I modify it?
- What should I return if there's no answer?

## Pattern 2 · Simulation (do exactly what the statement says)

Many easy problems just need careful step-by-step implementation:
- Loop over the input once, keep the state in a few variables.
- Watch **off-by-one** errors: `<` vs `<=`, and whether the range starts at 0 or 1.

```java
// template: one pass keeping a running answer
int best = initialValue;
for (int x : nums) {
    best = combine(best, x);   // e.g. Math.max(best, x), best + x ...
}
return best;
```

Problems here: Fizz Buzz, Steps to Zero, Richest Customer Wealth.

## Pattern 3 · Digit and number manipulation

```java
while (n > 0) {
    int lastDigit = n % 10;   // read the last digit
    n /= 10;                  // drop the last digit
}
// even/odd:  n % 2 == 0      or  (n & 1) == 0
// halve:     n / 2           or  n >> 1
```

## Pattern 4 · Choosing the right structure

| You need to… | Use | Cost |
|---|---|---|
| access by index | array / ArrayList | O(1) |
| check "have I seen x?" | HashSet | O(1) avg |
| count things / map key → value | HashMap or `int[26]` | O(1) avg |
| keep things sorted while inserting | TreeMap / TreeSet | O(log n) |
| get min/max repeatedly | PriorityQueue (heap) | O(log n) |
| last in, first out | ArrayDeque as stack | O(1) |
| first in, first out | ArrayDeque as queue | O(1) |

## Pattern 5 · Edge-case checklist (run through it before you submit)

```
[ ] empty input            [ ] single element
[ ] all equal elements     [ ] already sorted / reverse sorted
[ ] negatives and zero     [ ] very large values (int overflow → long)
[ ] duplicates             [ ] answer at the very start / very end
```

## Cheat sheet: complexity of common operations

| Structure | access | search | insert | delete |
|---|---|---|---|---|
| Array | O(1) | O(n) | O(n) | O(n) |
| ArrayList | O(1) | O(n) | O(1)* end | O(n) |
| LinkedList | O(n) | O(n) | O(1) at node | O(1) at node |
| HashMap / HashSet | - | O(1) avg | O(1) avg | O(1) avg |
| TreeMap / TreeSet | - | O(log n) | O(log n) | O(log n) |
| Heap (PriorityQueue) | min O(1) | O(n) | O(log n) | O(log n) poll |
| Stack / Queue (ArrayDeque) | top O(1) | O(n) | O(1) | O(1) |

| Algorithm | Time | Space |
|---|---|---|
| Binary search | O(log n) | O(1) |
| Sorting (Arrays.sort) | O(n log n) | O(log n) – O(n) |
| BFS / DFS on graph | O(V + E) | O(V) |
| Building a HashMap of n items | O(n) | O(n) |

\* amortised
