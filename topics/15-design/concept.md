# 15 · Design (Build a Data Structure) — Concept

"Design" problems give you an API (a class with methods) and ask you to implement it so every method meets a target complexity. They're **very common at Amazon** and in SDE-2 rounds, because they test whether you can pick and combine data structures.

---

## How to approach any design problem

```mermaid
flowchart LR
    A[List every method] --> B[Write the target<br/>complexity for each]
    B --> C[Pick structures that<br/>hit ALL targets]
    C --> D[Define the fields<br/>and invariants]
    D --> E[Code each method]
    E --> F[Walk through<br/>the example calls]
```

1. **List the operations** and their expected frequency.
2. **Target complexity** per operation (usually O(1) or O(log n)).
3. **Choose structures**: often a *combination* (e.g. HashMap + linked list).
4. **State the invariant**: what's always true about your fields between calls.
5. **Edge cases**: empty structure, duplicate keys, capacity limits, removing absent keys.

## Building a hash table from scratch (the core of this topic)

You already know `HashMap` from topic 01. Now build it:

```
key ──► hash(key) ──► index = hash % capacity ──► bucket (a linked list of entries)

buckets
 0 │ → (16, "a") → (32, "b") → null      ← collision: same index, chained
 1 │ → null
 2 │ → (2, "c") → null
 ...
15 │ → (15, "d") → null
```

| Choice | Options | Trade-off |
|---|---|---|
| collision handling | **chaining** (list per bucket), open addressing (probe the next slot) | chaining is simpler; open addressing is more cache-friendly |
| capacity | fixed prime (e.g. 1009, 10007) or grow when load > 0.75 | resizing keeps O(1) but rehashes everything (amortised) |
| bucket structure | linked list, or a tree when long (Java 8+) | tree caps the worst case at O(log n) |

### Basic implementation: HashSet with chaining

```java
class SimpleHashSet {
    private static final int BUCKETS = 10007;          // a prime spreads keys better
    private final List<Integer>[] table = new List[BUCKETS];

    private int idx(int key) { return Math.floorMod(key, BUCKETS); }

    void add(int key) {
        int i = idx(key);
        if (table[i] == null) table[i] = new LinkedList<>();
        if (!table[i].contains(key)) table[i].add(key);
    }
    void remove(int key) {
        int i = idx(key);
        if (table[i] != null) table[i].remove(Integer.valueOf(key));   // remove by value, not by index!
    }
    boolean contains(int key) {
        int i = idx(key);
        return table[i] != null && table[i].contains(key);
    }
}
```
With n keys spread over m buckets, each bucket has n/m keys on average → O(1 + n/m) per operation.

### When the key range is small: direct addressing

If keys are in `[0, 10⁶]`, a `boolean[1_000_001]` (or a `BitSet`) gives O(1) with no hashing at all. It trades memory for simplicity, so mention it and its cost.

## Common combinations you'll design in Levels 2 and 3

| Structure | Built from | Gives |
|---|---|---|
| LRU cache | HashMap + doubly linked list | get/put O(1), evict least recent |
| LFU cache | HashMap + per-frequency lists | get/put O(1) |
| Min stack | stack + stack of minimums | getMin O(1) |
| RandomizedSet | HashMap + ArrayList | insert/delete/getRandom O(1) |
| Time map | HashMap + sorted list + binary search | get by timestamp O(log n) |
| Hit counter / rate limiter | queue or circular buckets | count in a window |

## Java tips for design problems

- Mark fields `private final` where possible. It shows intent.
- On LeetCode, the class name is fixed (`MyHashSet`). In this repo the class is nested inside the problem file; paste just that class into LeetCode.
- Don't use the class you're asked to implement (no `HashSet` inside `MyHashSet`!).

---

Next: [patterns.md](patterns.md)
