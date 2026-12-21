# Merge Two Sorted Lists

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#21 Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) &nbsp;·&nbsp; **Topic:** Linked List

[← Previous](../04-reverse-linked-list/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-linked-list-cycle/README.md)

## Problem

You're given the heads of two **sorted** linked lists `list1` and `list2`. Merge them into one sorted list by **splicing together** their nodes, and return its head.

**Example 1**
```
Input:  list1 = [1,2,4], list2 = [1,3,4]
Output: [1,1,2,3,4,4]
```

**Example 2**
```
Input:  list1 = [], list2 = []
Output: []
```

**Example 3**
```
Input:  list1 = [], list2 = [0]
Output: [0]
```

**Constraints:** `0 <= nodes in each list <= 50`, `-100 <= Node.val <= 100`, both sorted.

## Your task

1. Open [`MergeTwoSortedLists.java`](MergeTwoSortedLists.java) and write your code where it says `TODO`.
2. Run it from this folder: `java MergeTwoSortedLists.java` (or `./judge.sh MergeTwoSortedLists` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Build the answer by repeatedly taking the smaller of the two current heads. Where do you attach it?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

A dummy node plus a `tail` pointer. When one list runs out, attach the rest of the other in one step.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Merge with a dummy and a tail.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Iterative**
```
dummy = new ListNode(0); tail = dummy
while l1 != null and l2 != null:
    if l1.val <= l2.val: tail.next = l1; l1 = l1.next
    else:                tail.next = l2; l2 = l2.next
    tail = tail.next
tail.next = (l1 != null) ? l1 : l2     // leftovers are already sorted
return dummy.next
```

**Dry run** `[1,2,4]` + `[1,3,4]` → 1(l1) 1(l2) 2 3 4(l1) then leftover 4 → `1,1,2,3,4,4`.

**Complexity:** Time **O(n + m)**, Space **O(1)** (we reuse nodes, no new ones).

**Recursive version** (elegant, O(n + m) stack):
```
merge(a, b): if a == null return b; if b == null return a
             if a.val <= b.val: a.next = merge(a.next, b); return a
             else: b.next = merge(a, b.next); return b
```

**`<=` vs `<`:** taking from l1 on ties keeps the merge **stable**, which matters in merge sort.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class MergeTwoSortedLists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0), tail = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }
        tail.next = (list1 != null) ? list1 : list2;
        return dummy.next;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1
2. example 2: both empty
3. example 3: first empty
4. second empty
5. one list entirely smaller
6. negatives interleaved

</details>

---

[← Previous](../04-reverse-linked-list/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../06-linked-list-cycle/README.md)
