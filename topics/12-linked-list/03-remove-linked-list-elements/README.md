# Remove Linked List Elements

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#203 Remove Linked List Elements](https://leetcode.com/problems/remove-linked-list-elements/) &nbsp;·&nbsp; **Topic:** Linked List

[← Previous](../02-remove-duplicates-from-sorted-list/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-reverse-linked-list/README.md)

## Problem

Given the `head` of a linked list and an integer `val`, remove **all** nodes with `Node.val == val` and return the new head.

**Example 1**
```
Input:  head = [1,2,6,3,4,5,6], val = 6
Output: [1,2,3,4,5]
```

**Example 2**
```
Input:  head = [], val = 1
Output: []
```

**Example 3**
```
Input:  head = [7,7,7,7], val = 7
Output: []
```

**Constraints:** `0 <= number of nodes <= 10^4`, `1 <= Node.val <= 50`, `0 <= val <= 50`

## Your task

1. Open [`RemoveLinkedListElements.java`](RemoveLinkedListElements.java) and write your code where it says `TODO`.
2. Run it from this folder: `java RemoveLinkedListElements.java` (or `./judge.sh RemoveLinkedListElements` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

What if the head itself (or several first nodes) must be removed? Avoid special cases with a dummy node.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

`dummy.next = head`, then walk with `cur = dummy`: if `cur.next.val == val`, skip it; otherwise move on. Return `dummy.next`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Dummy node + skip while walking.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Without a dummy** you need a loop just to remove matching nodes at the head, then the general loop. It's easy to get wrong (example 3 removes everything).

**With a dummy**
```
dummy = new ListNode(0, head)
cur = dummy
while cur.next != null:
    if cur.next.val == val: cur.next = cur.next.next
    else: cur = cur.next
return dummy.next
```
Every real node now has a predecessor, so deleting the head is no different from deleting any other node.

**Dry run** `[7,7,1]`, val 7: dummy→7 skip → dummy→7 skip → dummy→1 move → end → `[1]`.

**Complexity:** Time **O(n)**, Space **O(1)**.

**Recursive one-liner (O(n) stack):**
`head.next = removeElements(head.next, val); return head.val == val ? head.next : head;`

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class RemoveLinkedListElements {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0, head);
        ListNode cur = dummy;
        while (cur.next != null) {
            if (cur.next.val == val) cur.next = cur.next.next;
            else cur = cur.next;
        }
        return dummy.next;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: remove 6
2. example 2: empty list
3. example 3: remove everything
4. remove the head only
5. value not present
6. 10000 nodes, half removed (size)

</details>

---

[← Previous](../02-remove-duplicates-from-sorted-list/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-reverse-linked-list/README.md)
