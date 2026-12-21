# 12 · Linked List — Patterns & Cheat Sheet

**Signals:** `ListNode`, "in place", "O(1) extra space", "middle", "cycle", "reverse", "merge", "remove nth".

```mermaid
flowchart TD
    A{Linked list problem} --> B{Head may change?}
    B -->|yes| B1[Dummy node]
    A --> C{Middle / cycle / k-th from end?}
    C -->|yes| C1[Fast and slow pointers]
    A --> D{Order must flip?}
    D -->|yes| D1[Reverse: prev, cur, next]
    A --> E{Two sorted lists?}
    E -->|yes| E1[Merge with a tail pointer]
    A --> F{Two lists meet?}
    F -->|yes| F1[Switch heads trick]
```

---

## Pattern 1 · Fast & slow pointers

```java
ListNode slow = head, fast = head;
while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
// slow = middle (second middle for even length)
```
- **Cycle:** if `slow == fast` at some point, there's a cycle.
- **Cycle start (Level 2):** after they meet, move one pointer to head; advance both by 1; they meet at the start.

Problems: *Middle of the Linked List*, *Linked List Cycle*, *Palindrome Linked List* (find middle).

## Pattern 2 · Skip / delete while walking

```java
ListNode cur = dummy;
while (cur.next != null) {
    if (shouldDelete(cur.next)) cur.next = cur.next.next;   // don't advance: check the new next
    else cur = cur.next;
}
```
Problems: *Remove Duplicates from Sorted List*, *Remove Linked List Elements*.

## Pattern 3 · Reverse in place

```java
ListNode prev = null, cur = head;
while (cur != null) { ListNode next = cur.next; cur.next = prev; prev = cur; cur = next; }
return prev;
```
Recursive: `rev(head)`: reverse the rest, then `head.next.next = head; head.next = null`.
Problems: *Reverse Linked List*, *Palindrome Linked List* (reverse the second half).

## Pattern 4 · Merge with a dummy and a tail

```
dummy → (tail) ... always attach the smaller head, advance it; at the end attach the leftover list
```
Problems: *Merge Two Sorted Lists*. Level 2/3: *Sort List* (merge sort), *Merge k Sorted Lists* (heap).

## Pattern 5 · Two lists meet: switch heads

Walk `a` through A then B, and `b` through B then A. Both travel `lenA + lenB`, so they line up at the intersection (or both reach null together).
```
A:      a1 → a2 ↘
                  c1 → c2 → c3
B: b1 → b2 → b3 ↗
```
Problems: *Intersection of Two Linked Lists*.

## Pattern 6 · Find middle + reverse half + compare

Combines patterns 1 and 3, with O(1) extra space.
Problems: *Palindrome Linked List*. Level 2: *Reorder List* (middle + reverse + weave).

## Coming in Level 2 / 3

- Remove Nth Node From End (gap of n between two pointers)
- Linked List Cycle II (find the start), Find the Duplicate Number (array as a linked list)
- Add Two Numbers, Copy List with Random Pointer (hash map or interleaving)
- Reverse Linked List II (sub-range), Swap Nodes in Pairs, Rotate List
- LRU Cache (hash map + doubly linked list)
- Reverse Nodes in k-Group, Merge k Sorted Lists (Level 3)

## Cheat sheet

| Goal | Tool |
|---|---|
| head may be deleted/changed | `dummy.next = head`, return `dummy.next` |
| middle | fast/slow, `while (fast != null && fast.next != null)` |
| first middle of an even list | `while (fast.next != null && fast.next.next != null)` |
| cycle | fast/slow meet |
| reverse | prev / cur / next |
| k-th from the end | move `fast` k steps first |
| compare two lists | walk both in lockstep |

**Always test:** empty list (`null`), one node, two nodes, odd vs even length.
