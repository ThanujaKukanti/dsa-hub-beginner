# Design HashMap

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#706 Design HashMap](https://leetcode.com/problems/design-hashmap/) &nbsp;·&nbsp; **Topic:** Design (Build a Data Structure)

[← Previous](../02-design-hashset/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Design a HashMap **without using any built-in hash table libraries**.

Implement `MyHashMap`:
- `void put(int key, int value)`: insert or **update** the value for `key`.
- `int get(int key)`: the value for `key`, or `-1` if there is no mapping.
- `void remove(key)`: remove the mapping for `key` if it exists.

**Example**
```
MyHashMap map = new MyHashMap();
map.put(1, 1); map.put(2, 2);
map.get(1);      // 1
map.get(3);      // -1
map.put(2, 1);   // update
map.get(2);      // 1
map.remove(2);
map.get(2);      // -1
```

**Constraints:** `0 <= key, value <= 10^6`, at most `10^4` calls.

*(In this file, `MyHashMap` is a nested class. Paste only that class into LeetCode.)*

## Your task

1. Open [`DesignHashMap.java`](DesignHashMap.java) and write your code where it says `TODO`.
2. Run it from this folder: `java DesignHashMap.java` (or `./judge.sh DesignHashMap` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Same as Design HashSet, but each bucket stores (key, value) nodes, and `put` must **update** an existing key instead of adding a duplicate.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Use a linked list of nodes per bucket with a dummy head node: deleting then needs no special case for the first node.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Hash table with separate chaining**, with key/value nodes and a dummy head per bucket.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Structure**
```
class Node { int key, val; Node next; }
Node[] buckets  (size 10007, each starting with a dummy head)

put(k, v):  prev = findPrev(bucket, k)
            if prev.next exists → update its val
            else append a new node after prev
get(k):     node = findPrev(...).next → node == null ? -1 : node.val
remove(k):  prev = findPrev(...); if prev.next != null → prev.next = prev.next.next
```
`findPrev` returns the node **before** the one with key `k` (or the last node). With the dummy head it always exists, so remove/put need no special cases.

```
bucket 5: dummy → (5, 50) → (10012, 7) → null
remove(5): prev = dummy → dummy.next = (10012, 7)
```

**Complexity:** **O(1) average** per operation (O(n/m) bucket length), worst case O(n). Space O(m + n).

**Follow-ups**
- **Generic keys** (`K`): use `key.hashCode()`, then `Math.floorMod(h, m)` (hash codes can be negative!), and `equals()` to compare.
- **Resize** when size > 0.75·m: allocate 2m buckets and re-insert every node.
- **Open addressing** alternative: a single array, probe `i, i+1, i+2…` on collision; deletions need "tombstones".

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class DesignHashMap {

    static class MyHashMap {
        private static final int BUCKETS = 10007;

        private static final class Node {
            int key, val;
            Node next;
            Node(int key, int val) { this.key = key; this.val = val; }
        }

        private final Node[] heads = new Node[BUCKETS];   // each a dummy head, created lazily

        private Node findPrev(int key) {
            int i = key % BUCKETS;
            if (heads[i] == null) heads[i] = new Node(-1, -1);
            Node prev = heads[i];
            while (prev.next != null && prev.next.key != key) prev = prev.next;
            return prev;
        }

        public MyHashMap() {
        }

        public void put(int key, int value) {
            Node prev = findPrev(key);
            if (prev.next != null) prev.next.val = value;
            else prev.next = new Node(key, value);
        }

        public int get(int key) {
            Node node = findPrev(key).next;
            return node == null ? -1 : node.val;
        }

        public void remove(int key) {
            Node prev = findPrev(key);
            if (prev.next != null) prev.next = prev.next.next;
        }
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example sequence
2. update keeps one entry
3. colliding keys stay separate
4. value 0 is a real value
5. boundaries key 0 and 1000000
6. [perf] 10^5 puts + 10^5 gets

</details>

---

[← Previous](../02-design-hashset/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
