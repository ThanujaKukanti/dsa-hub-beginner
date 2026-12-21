# 15 · Design — Patterns & Cheat Sheet

**Signals:** "Implement the class …", "design a …", a list of method signatures, "each call must be O(1)".

---

## Pattern 1 · Counters per category

When the state is just "how many slots are left" per type, an `int[]` indexed by type is the whole design.
```
ParkingSystem(big=1, medium=1, small=0)  → slots = [_, 1, 1, 0]
addCar(1) → slots[1]-- → true;  addCar(3) → slots[3] == 0 → false
```
Problems: *Design Parking System*.

## Pattern 2 · Hash table with chaining

```
index = floorMod(hash(key), capacity)
bucket = linked list of (key, value) nodes
put: update if the key exists, else insert at the head
get: walk the bucket
remove: unlink the node with the key
```
Problems: *Design HashSet*, *Design HashMap*.

**Talking points interviewers look for:**
- why a **prime** capacity (fewer patterns colliding),
- what **load factor** is and when to **resize**,
- worst case O(n) with a bad hash, and how Java mitigates it (treeified buckets),
- direct addressing (`boolean[10⁶+1]`) as the simple alternative, and its memory cost.

## Pattern 3 · Dummy head per bucket

As with linked lists (topic 12), a sentinel node per bucket removes the "delete the first node" special case.

## Pattern 4 · Combine two structures (preview)

| Need | Combine |
|---|---|
| O(1) lookup **and** order (recency / insertion) | HashMap + doubly linked list (LRU) |
| O(1) lookup **and** random pick | HashMap + ArrayList (swap with last on delete) |
| O(1) push/pop **and** min | stack + min-stack |
| fast lookup **and** sorted order | HashMap + TreeMap, or TreeMap alone (O(log n)) |

## Checklist for every design answer

```
[ ] every method's complexity stated
[ ] fields + invariant explained
[ ] edge cases: empty, duplicate insert, remove missing key, capacity 0
[ ] "what if it must be thread-safe?" → synchronized methods / locks / ConcurrentHashMap
[ ] "what if data doesn't fit in memory?" → sharding / consistent hashing (SDE-2 follow-up)
```

## Coming in Level 2 / 3

- Min Stack, Design Linked List, Design Circular Queue, Time Based Key-Value Store
- LRU Cache (★ very frequent), Insert Delete GetRandom O(1), Snapshot Array
- Design Twitter, Design Hit Counter, Design Underground System
- LFU Cache, All O`one Data Structure, Design In-Memory File System (Level 3)
