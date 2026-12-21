# 01 · Arrays & Hashing — Concept

Two of the most important tools in interviews: the **array** (fast access by position) and the **hash table** (fast access by key).

---

## Part A · Arrays

### How an array lives in memory

An array is **one contiguous block of memory**. Every element has the same size, so the address of element `i` is computed directly:

```
address(i) = base + i × elementSize        →  access is O(1)

index:     0     1     2     3     4
         ┌─────┬─────┬─────┬─────┬─────┐
nums  →  │  7  │  2  │  9  │  4  │  1  │
         └─────┴─────┴─────┴─────┴─────┘
address: 1000  1004  1008  1012  1016      (int = 4 bytes)
```

### Operations and their cost

| Operation | Cost | Why |
|---|---|---|
| read / write `a[i]` | O(1) | address computed directly |
| search for a value | O(n) | must look at each element (O(log n) if sorted → binary search) |
| insert / delete in the middle | O(n) | elements after it must shift |
| insert / delete at the end (ArrayList) | O(1) amortised | no shifting |

```
insert 5 at index 1:   [7, 2, 9, 4, 1]
                          ↓ shift right →
                       [7, 5, 2, 9, 4, 1]     ← 4 elements moved: O(n)
```

### Dynamic array (how `ArrayList` works), basic implementation

A fixed array that **doubles** when full. Doubling makes `add` O(1) amortised (see Foundations).

```java
class MyArrayList {
    private int[] data = new int[2];
    private int size = 0;

    void add(int x) {                       // O(1) amortised
        if (size == data.length) data = java.util.Arrays.copyOf(data, size * 2);
        data[size++] = x;
    }

    int get(int i) {                        // O(1)
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException();
        return data[i];
    }

    void removeAt(int i) {                  // O(n): shift left
        for (int j = i; j < size - 1; j++) data[j] = data[j + 1];
        size--;
    }

    int size() { return size; }
}
```

### Java arrays vs ArrayList

| | `int[]` | `ArrayList<Integer>` |
|---|---|---|
| size | fixed | grows |
| stores | primitives (fast, compact) | boxed `Integer` objects (slower) |
| length | `a.length` | `list.size()` |
| use when | size known; performance | size unknown; need add/remove |

---

## Part B · Hashing

### The idea

We want to look up by **key** (a word, a number, a pair) in O(1). A **hash function** turns the key into an array index:

```
key "cat" ──hash()──► 1,532,781 ──% capacity (8)──► bucket 5

buckets:  0    1    2    3    4    5        6    7
        ┌────┬────┬────┬────┬────┬────────┬────┬────┐
        │    │    │    │    │    │ "cat"  │    │    │
        └────┴────┴────┴────┴────┴────────┴────┴────┘
```

### Collisions

Two different keys can land in the same bucket. Java's `HashMap` uses **separate chaining**: each bucket holds a small list (it becomes a balanced tree when a bucket gets very long).

```
bucket 5 → ["cat"] → ["act"] → null      (both hashed to 5)
```

- **Load factor** = entries / buckets. Java resizes (doubles the buckets and re-inserts everything) when it exceeds **0.75**, which keeps chains short. So get/put/remove are **O(1) on average**.
- Worst case (everything collides) is O(n), which is rare with a good hash function.

### Basic implementation: hash map with chaining

```java
class MyHashMap {
    private static class Node {
        int key, val; Node next;
        Node(int k, int v, Node n) { key = k; val = v; next = n; }
    }
    private Node[] buckets = new Node[16];
    private int size = 0;

    private int index(int key, int cap) { return Math.floorMod(Integer.hashCode(key), cap); }

    void put(int key, int val) {
        int i = index(key, buckets.length);
        for (Node n = buckets[i]; n != null; n = n.next)
            if (n.key == key) { n.val = val; return; }        // update existing
        buckets[i] = new Node(key, val, buckets[i]);           // insert at head of the chain
        if (++size > buckets.length * 3 / 4) resize();         // keep load factor <= 0.75
    }

    Integer get(int key) {
        for (Node n = buckets[index(key, buckets.length)]; n != null; n = n.next)
            if (n.key == key) return n.val;
        return null;
    }

    private void resize() {
        Node[] old = buckets;
        buckets = new Node[old.length * 2];
        for (Node head : old)
            for (Node n = head; n != null; n = n.next) {
                int i = index(n.key, buckets.length);
                buckets[i] = new Node(n.key, n.val, buckets[i]);
            }
    }
}
```

(You'll build the full version in topic 15 · Design: *Design HashMap*.)

### Java hashing tools

```java
Set<Integer> seen = new HashSet<>();
seen.add(5); seen.contains(5); seen.remove(5);

Map<Integer, Integer> count = new HashMap<>();
count.merge(x, 1, Integer::sum);           // count[x]++
count.getOrDefault(x, 0);
count.containsKey(x);

// Fixed small alphabet? An array is faster than a HashMap:
int[] freq = new int[26];                  // 'a'..'z'
freq[c - 'a']++;
```

> **Custom keys** (like a pair `(r, c)`) need `equals()` and `hashCode()`. Easy options: encode as a `String` (`r + "," + c`), as a `long` (`(long) r << 32 | c`), or use a Java 16+ `record`.

### HashMap vs TreeMap

| | HashMap | TreeMap |
|---|---|---|
| get/put | O(1) average | O(log n) |
| order | none | keys sorted |
| extras | - | `floorKey`, `ceilingKey`, `firstKey`… |

---

Next: [patterns.md](patterns.md)
