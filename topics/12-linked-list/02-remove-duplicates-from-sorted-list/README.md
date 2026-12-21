# Remove Duplicates from Sorted List

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#83 Remove Duplicates from Sorted List](https://leetcode.com/problems/remove-duplicates-from-sorted-list/) &nbsp;·&nbsp; **Topic:** Linked List

[← Previous](../01-middle-of-the-linked-list/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-remove-linked-list-elements/README.md)

## Problem

Given the `head` of a **sorted** linked list, delete all duplicates so each value appears only once. Return the list, still sorted.

**Example 1**
```
Input:  head = [1,1,2]
Output: [1,2]
```

**Example 2**
```
Input:  head = [1,1,2,3,3]
Output: [1,2,3]
```

**Constraints:** `0 <= number of nodes <= 300`, `-100 <= Node.val <= 100`, sorted ascending.

## Your task

1. Open [`RemoveDuplicatesSortedList.java`](RemoveDuplicatesSortedList.java) and write your code where it says `TODO`.
2. Run it from this folder: `java RemoveDuplicatesSortedList.java` (or `./judge.sh RemoveDuplicatesSortedList` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Sorted means duplicates are next to each other. Compare each node with its next node.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

If `cur.val == cur.next.val`, unlink the next node (`cur.next = cur.next.next`) but **don't** move `cur`: there may be more duplicates.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Skip / delete while walking.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
cur = head
while cur != null and cur.next != null:
    if cur.val == cur.next.val: cur.next = cur.next.next     // drop the duplicate
    else: cur = cur.next
return head
```

**Dry run** `1 → 1 → 1 → 2`: cur=1 (first): next is 1 → skip → `1 → 1 → 2` → next is 1 → skip → `1 → 2` → next is 2 → move → cur=2 → end.

**Why not advance after deleting?** For `1,1,1`, advancing after the first deletion would leave the third 1.

**Complexity:** Time **O(n)**, Space **O(1)**.

**The head never changes** (the first node always survives), so no dummy is needed here. In *Remove Duplicates from Sorted List II* (Level 2: delete **all** nodes that had duplicates), the head can disappear and you need a dummy.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class RemoveDuplicatesSortedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public ListNode deleteDuplicates(ListNode head) {
        ListNode cur = head;
        while (cur != null && cur.next != null) {
            if (cur.val == cur.next.val) cur.next = cur.next.next;
            else cur = cur.next;
        }
        return head;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [1,1,2]
2. example 2: [1,1,2,3,3]
3. edge: empty list
4. triple duplicates [1,1,1]
5. no duplicates [-3,0,4]

</details>

---

[← Previous](../01-middle-of-the-linked-list/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-remove-linked-list-elements/README.md)
