# Design HashSet

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#705 Design HashSet](https://leetcode.com/problems/design-hashset/) &nbsp;·&nbsp; **Topic:** Design (Build a Data Structure)

[← Previous](../01-design-parking-system/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-design-hashmap/README.md)

## Problem

Design a HashSet **without using any built-in hash table libraries** (no `HashSet`, `HashMap`, `Hashtable`…).

Implement `MyHashSet`:
- `void add(key)`: insert `key` into the set.
- `boolean contains(key)`: whether `key` is in the set.
- `void remove(key)`: remove `key`; do nothing if it isn't there.

**Example**
```
MyHashSet set = new MyHashSet();
set.add(1); set.add(2);
set.contains(1);   // true
set.contains(3);   // false
set.add(2);        // already present
set.contains(2);   // true
set.remove(2);
set.contains(2);   // false
```

**Constraints:** `0 <= key <= 10^6`, at most `10^4` calls.

*(In this file, `MyHashSet` is a nested class. Paste only that class into LeetCode.)*

## Your task

1. Open [`DesignHashSet.java`](DesignHashSet.java) and write your code where it says `TODO`.
2. Run it from this folder: `java DesignHashSet.java` (or `./judge.sh DesignHashSet` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Simplest valid answer: keys are at most 10⁶, so a `boolean[1_000_001]` works. Then try the "real" version with hashing.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Real version: an array of buckets (prime size, e.g. 1009 or 10007); each bucket is a small list. `index = key % size`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Hash table with separate chaining.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Option A: direct addressing** (`boolean[1_000_001]`): O(1) everything, ~1 MB of memory regardless of how many keys exist. Valid here because keys are bounded, but it doesn't generalise (keys up to 10¹⁸? strings?).

**Option B: chaining (what interviewers want to see)**
```
buckets = array of BUCKETS lists     (BUCKETS = 10007, a prime)
idx(key) = key % BUCKETS
add:      if key not in bucket → append
remove:   delete the key from the bucket if present
contains: scan the bucket
```

```
key 3     → bucket 3     → [3]
key 10010 → bucket 3     → [3, 10010]   (collision → chained)
```

**Complexity:** with n keys and m buckets, average bucket length = n/m → operations O(1 + n/m) → **O(1) average**. Worst case O(n) if everything collides. Space **O(m + n)**.

**Talking points**
- **Why prime?** Keys often follow patterns (multiples of 10, of 2…). With a prime modulus, those patterns spread evenly instead of landing in a few buckets.
- **Resizing:** if n grows unbounded, double the buckets when n/m > 0.75 and rehash, so operations stay O(1) amortised.
- **`List.remove(int)` trap:** in Java, `list.remove(key)` with an `int` removes by **index**! Use `remove(Integer.valueOf(key))`.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class DesignHashSet {

    static class MyHashSet {
        private static final int BUCKETS = 10007;
        private final List<Integer>[] table;

        @SuppressWarnings("unchecked")
        public MyHashSet() {
            table = new List[BUCKETS];
        }

        private List<Integer> bucket(int key, boolean create) {
            int i = key % BUCKETS;
            if (table[i] == null && create) table[i] = new LinkedList<>();
            return table[i];
        }

        public void add(int key) {
            List<Integer> b = bucket(key, true);
            if (!b.contains(key)) b.add(key);
        }

        public void remove(int key) {
            List<Integer> b = bucket(key, false);
            if (b != null) b.remove(Integer.valueOf(key));
        }

        public boolean contains(int key) {
            List<Integer> b = bucket(key, false);
            return b != null && b.contains(key);
        }
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example sequence
2. remove a key that isn't there
3. colliding keys (0 and 10007 and 20014 if you use 10007 buckets)
4. boundary keys 0 and 1000000
5. [perf] 10^4 adds + 10^4 lookups

</details>

---

[← Previous](../01-design-parking-system/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-design-hashmap/README.md)
