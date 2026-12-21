# Middle of the Linked List

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#876 Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/) &nbsp;·&nbsp; **Topic:** Linked List

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-remove-duplicates-from-sorted-list/README.md)

## Problem

Given the `head` of a singly linked list, return the **middle node**. If there are two middle nodes, return the **second** one.

**Example 1**
```
Input:  head = [1,2,3,4,5]
Output: [3,4,5]     (the node with value 3)
```

**Example 2**
```
Input:  head = [1,2,3,4,5,6]
Output: [4,5,6]     (two middles, 3 and 4 → return 4)
```

**Constraints:** `1 <= number of nodes <= 100`

## Your task

1. Open [`MiddleOfLinkedList.java`](MiddleOfLinkedList.java) and write your code where it says `TODO`.
2. Run it from this folder: `java MiddleOfLinkedList.java` (or `./judge.sh MiddleOfLinkedList` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Two passes work: count the nodes, then walk n/2 steps. Can you do it in one pass?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Move one pointer by 1 and another by 2. When the fast one reaches the end, where is the slow one?

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Fast & slow pointers.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Two passes:** count `n`, then walk `n / 2` steps from the head. O(n) time, O(1) space, two passes.

**One pass: fast & slow**
```
slow = fast = head
while fast != null and fast.next != null:
    slow = slow.next
    fast = fast.next.next
return slow
```
Fast moves twice as far, so when it has covered the whole list, slow has covered half.

**Dry run**
```
odd  1 2 3 4 5:    (s,f) = (1,1) → (2,3) → (3,5)  fast.next null → slow=3
even 1 2 3 4 5 6:  (1,1) → (2,3) → (3,5) → (4,null) → slow=4  (second middle ✓)
```

**Complexity:** Time **O(n)**, Space **O(1)**.

**Variant:** to get the **first** middle of an even list (needed in *Palindrome Linked List* and *Reorder List*), loop while `fast.next != null && fast.next.next != null`.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class MiddleOfLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public ListNode middleNode(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 4 tests check</b></summary>

1. example 1: [1,2,3,4,5]
2. example 2: [1,2,3,4,5,6]
3. edge: single [7]
4. two nodes [1,2] -> second

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-remove-duplicates-from-sorted-list/README.md)
