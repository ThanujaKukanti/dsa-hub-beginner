# Reverse Linked List

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#206 Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) &nbsp;·&nbsp; **Topic:** Linked List

[← Previous](../03-remove-linked-list-elements/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-merge-two-sorted-lists/README.md)

## Problem

Given the `head` of a singly linked list, reverse the list and return the **new head**.

**Example 1**
```
Input:  head = [1,2,3,4,5]
Output: [5,4,3,2,1]
```

**Example 2**
```
Input:  head = [1,2]
Output: [2,1]
```

**Example 3**
```
Input:  head = []
Output: []
```

**Constraints:** `0 <= number of nodes <= 5000`

**Follow-up:** implement it both iteratively and recursively.

## Your task

1. Open [`ReverseLinkedList.java`](ReverseLinkedList.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ReverseLinkedList.java` (or `./judge.sh ReverseLinkedList` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Walk the list and flip each `next` pointer to point backwards. What do you need to remember so you don't lose the rest of the list?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Three pointers: `prev`, `cur`, `next`. Save `next = cur.next` before you overwrite `cur.next = prev`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Reverse in place** (prev / cur / next).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Iterative (O(1) space)**
```
prev = null, cur = head
while cur != null:
    next = cur.next      // 1. save the rest
    cur.next = prev      // 2. flip the pointer
    prev = cur           // 3. advance prev
    cur = next           // 4. advance cur
return prev              // prev is the old tail = new head
```

**Dry run**
```
null  1→2→3        prev=null cur=1
null←1  2→3        prev=1    cur=2
null←1←2  3        prev=2    cur=3
null←1←2←3         prev=3    cur=null → return 3
```

**Recursive (O(n) stack)**
```
reverse(head):
    if head == null or head.next == null: return head
    newHead = reverse(head.next)     // the rest is reversed, ending at head.next
    head.next.next = head            // put head after its old successor
    head.next = null
    return newHead
```

**Complexity:** both **O(n)** time; iterative O(1) space, recursive O(n) stack. Say why you'd prefer iterative for 10⁵+ nodes (stack overflow risk).

This snippet is used inside many harder problems: Palindrome List, Reorder List, Reverse k-Group. Make it automatic.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ReverseLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public ListNode reverseList(ListNode head) {
        ListNode prev = null, cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [1,2,3,4,5]
2. example 2: [1,2]
3. example 3: empty
4. single node
5. [perf] 100000 nodes: new head value

</details>

---

[← Previous](../03-remove-linked-list-elements/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-merge-two-sorted-lists/README.md)
