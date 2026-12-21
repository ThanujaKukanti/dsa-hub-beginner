# Linked List Cycle

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#141 Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) &nbsp;·&nbsp; **Topic:** Linked List

[← Previous](../05-merge-two-sorted-lists/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../07-intersection-of-two-linked-lists/README.md)

## Problem

Given `head`, determine whether the linked list has a **cycle**: some node can be reached again by continuously following `next`. Return `true` if there is a cycle.

(LeetCode describes the cycle with an index `pos` where the tail connects; `pos = -1` means no cycle. `pos` is not passed to your function.)

**Example 1**
```
Input:  head = [3,2,0,-4], pos = 1     (tail -4 links back to node 2)
Output: true
```

**Example 2**
```
Input:  head = [1,2], pos = 0
Output: true
```

**Example 3**
```
Input:  head = [1], pos = -1
Output: false
```

**Constraints:** `0 <= nodes <= 10^4`

**Follow-up:** solve it with O(1) memory.

## Your task

1. Open [`LinkedListCycle.java`](LinkedListCycle.java) and write your code where it says `TODO`.
2. Run it from this folder: `java LinkedListCycle.java` (or `./judge.sh LinkedListCycle` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

A HashSet of visited **nodes** (not values!) works with O(n) memory.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

For O(1): a slow pointer (1 step) and a fast pointer (2 steps). If there's a cycle, the fast one eventually catches up.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Fast & slow pointers** (Floyd's cycle detection).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: HashSet of nodes**: if you see a node twice, there's a cycle. O(n) time, **O(n)** space. (Values may repeat, so store node references.)

**Approach 2: Floyd's tortoise and hare (O(1) space)**
```
slow = fast = head
while fast != null and fast.next != null:
    slow = slow.next
    fast = fast.next.next
    if slow == fast: return true
return false
```

**Why they must meet:** once both are inside the cycle, the gap between them shrinks by exactly 1 each step (fast gains 1 node per step). So it can't jump over slow; it reaches gap 0 within one lap.

```
3 → 2 → 0 → -4
    ↑________↓
```

**Complexity:** Time **O(n)**, Space **O(1)**.

**Follow-up (Level 2, *Linked List Cycle II*):** find where the cycle starts. After they meet, reset one pointer to `head` and move both one step at a time; they meet at the cycle's entrance.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class LinkedListCycle {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 8 tests check</b></summary>

1. example 1: [3,2,0,-4], pos=1
2. example 2: [1,2], pos=0
3. example 3: [1], no cycle
4. edge: empty list
5. single node pointing to itself
6. same values, no cycle [5,5,5]
7. 10000 nodes, tail -> middle
8. 10000 nodes, no cycle

</details>

---

[← Previous](../05-merge-two-sorted-lists/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../07-intersection-of-two-linked-lists/README.md)
