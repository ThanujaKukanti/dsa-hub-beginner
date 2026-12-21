# Intersection of Two Linked Lists

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#160 Intersection of Two Linked Lists](https://leetcode.com/problems/intersection-of-two-linked-lists/) &nbsp;·&nbsp; **Topic:** Linked List

[← Previous](../06-linked-list-cycle/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../08-palindrome-linked-list/README.md)

## Problem

Given the heads of two singly linked lists `headA` and `headB`, return the **node** at which the two lists intersect (the first node shared by both), or `null` if they don't intersect. The lists have no cycles and must keep their original structure.

```
A:        a1 → a2 ↘
                    c1 → c2 → c3
B:   b1 → b2 → b3 ↗
                    ↑ answer: node c1
```

**Example 1**
```
Input:  listA = [4,1,8,4,5], listB = [5,6,1,8,4,5], shared part = [8,4,5]
Output: the node with value 8
```
Note: the two `1`s are different nodes. Intersection is by **reference**, not by value.

**Example 2**
```
Input:  listA = [2,6,4], listB = [1,5], no shared part
Output: null
```

**Constraints:** up to `3 * 10^4` nodes per list.

**Follow-up:** O(m + n) time and O(1) memory.

## Your task

1. Open [`IntersectionOfTwoLists.java`](IntersectionOfTwoLists.java) and write your code where it says `TODO`.
2. Run it from this folder: `java IntersectionOfTwoLists.java` (or `./judge.sh IntersectionOfTwoLists` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

A HashSet of A's nodes, then walk B. That's O(m + n) time but O(m) memory.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

O(1): walk pointer `a` through A then B, and `b` through B then A. Both travel the same total distance. Where do they meet?

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Two lists meet: switch heads** (equalise the path lengths).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: HashSet** of nodes from A; the first node of B found in the set is the answer. O(m + n) time, O(m) space.

**Approach 2: length difference**: count both lengths, advance the longer list's pointer by the difference, then walk together until the pointers are equal. O(m + n) time, O(1) space.

**Approach 3: switch heads (same idea, no counting)**
```
a = headA, b = headB
while a != b:
    a = (a == null) ? headB : a.next
    b = (b == null) ? headA : b.next
return a       // the intersection, or null
```
If A = x + c and B = y + c (c = shared tail length), pointer `a` walks x + c + y and pointer `b` walks y + c + x, so they arrive at the shared start at the same step. With no intersection, both reach `null` together after m + n steps and the loop ends.

**Complexity:** Time **O(m + n)**, Space **O(1)**.

**Pitfall:** comparing `a.val == b.val` instead of `a == b`. Values can match on different nodes, as in example 1.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class IntersectionOfTwoLists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }
        return a;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: meets at 8
2. example 2: no intersection
3. same length lists
4. intersect at the first node of A
5. identical heads
6. long A, short B

</details>

---

[← Previous](../06-linked-list-cycle/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../08-palindrome-linked-list/README.md)
