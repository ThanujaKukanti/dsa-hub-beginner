# 12 · Linked List — Concept

A linked list stores elements in **nodes** scattered in memory; each node points to the next one. There's no index arithmetic: to reach the 5th node you must walk past the first 4.

---

## Structure

```
head
 │
 ▼
┌───┬───┐    ┌───┬───┐    ┌───┬───┐    ┌───┬──────┐
│ 1 │ ●─┼───►│ 2 │ ●─┼───►│ 3 │ ●─┼───►│ 4 │ null │
└───┴───┘    └───┴───┘    └───┴───┘    └───┴──────┘
 val next
```

```java
class ListNode {                 // exactly LeetCode's definition
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
```

**Doubly linked list:** each node also has `prev`. Used by LRU caches and Java's `LinkedList`.

## Array vs linked list

| Operation | Array | Linked list |
|---|---|---|
| access i-th | **O(1)** | O(n) |
| insert/delete at the head | O(n) (shift) | **O(1)** |
| insert/delete after a known node | O(n) | **O(1)** |
| search | O(n) | O(n) |
| memory | compact, cache-friendly | extra pointer per node |

## The core moves (draw them every time!)

### Traverse
```java
for (ListNode cur = head; cur != null; cur = cur.next) { /* use cur.val */ }
```

### Insert after node `p`
```
p ──► q          new node x:   x.next = p.next;   p.next = x;      (order matters!)
p ──► x ──► q
```

### Delete the node after `p`
```
p ──► x ──► q        p.next = p.next.next;          (x is skipped; the GC frees it)
p ─────────► q
```

### Reverse (the most important linked-list skill)
```
null   1 ──► 2 ──► 3 ──► null
prev  cur

step:  next = cur.next;  cur.next = prev;  prev = cur;  cur = next;

null ◄── 1     2 ──► 3          prev=1, cur=2
null ◄── 1 ◄── 2     3          prev=2, cur=3
null ◄── 1 ◄── 2 ◄── 3          prev=3, cur=null → new head = prev
```

## The dummy (sentinel) node trick

When the head itself might change (deleting the head, merging two lists), put a fake node in front:
```java
ListNode dummy = new ListNode(0);
dummy.next = head;
// ... work using a pointer that starts at dummy ...
return dummy.next;          // the real head, even if the original head was removed
```
That removes every "special case for the head" branch.

## Fast and slow pointers

Two pointers moving at speeds 1 and 2:
- when `fast` reaches the end, `slow` is at the **middle**,
- if there's a **cycle**, `fast` eventually laps `slow` and they **meet**.

```
1 → 2 → 3 → 4 → 5
s/f
    s   f
        s       f        fast at the end → slow at 3 (middle)
```

## Basic implementation: a tiny singly linked list

```java
class MyLinkedList {
    private final ListNode dummy = new ListNode(0);
    private int size = 0;

    int get(int index) {                         // O(index)
        if (index < 0 || index >= size) return -1;
        ListNode cur = dummy.next;
        for (int i = 0; i < index; i++) cur = cur.next;
        return cur.val;
    }

    void addAtIndex(int index, int val) {        // O(index)
        if (index < 0 || index > size) return;
        ListNode prev = dummy;
        for (int i = 0; i < index; i++) prev = prev.next;
        prev.next = new ListNode(val, prev.next);
        size++;
    }

    void deleteAtIndex(int index) {              // O(index)
        if (index < 0 || index >= size) return;
        ListNode prev = dummy;
        for (int i = 0; i < index; i++) prev = prev.next;
        prev.next = prev.next.next;
        size--;
    }
}
```
(Full practice of this design: LeetCode 707 *Design Linked List*, in Level 2.)

## Classic bugs

- `NullPointerException`: always check `cur != null` (and `cur.next != null` before `cur.next.next`).
- Losing the rest of the list: save `next` **before** changing `cur.next`.
- Forgetting to return the new head (after reversing, it's `prev`, not `head`).

---

Next: [patterns.md](patterns.md)
