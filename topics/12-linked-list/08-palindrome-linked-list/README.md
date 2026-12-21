# Palindrome Linked List

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#234 Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/) &nbsp;·&nbsp; **Topic:** Linked List

[← Previous](../07-intersection-of-two-linked-lists/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Given the `head` of a singly linked list, return `true` if it is a palindrome (reads the same forward and backward).

**Example 1**
```
Input:  head = [1,2,2,1]
Output: true
```

**Example 2**
```
Input:  head = [1,2]
Output: false
```

**Constraints:** `1 <= nodes <= 10^5`, `0 <= Node.val <= 9`

**Follow-up:** O(n) time and **O(1)** extra space.

## Your task

1. Open [`PalindromeLinkedList.java`](PalindromeLinkedList.java) and write your code where it says `TODO`.
2. Run it from this folder: `java PalindromeLinkedList.java` (or `./judge.sh PalindromeLinkedList` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Easy version: copy the values into an ArrayList and use two pointers. That's O(n) space.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

O(1) space: find the middle (fast/slow), reverse the second half, then compare the two halves node by node.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Find the middle + reverse half + compare** (combines two core patterns).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: copy to an array** → two pointers from both ends. O(n) time, **O(n)** space.

**Approach 2: O(1) space**
```
1. slow/fast to find the end of the first half
       1 → 2 → 3 → 2 → 1          slow stops at 3 (odd) / at the first middle (even)
2. reverse the list after slow:    1 → 2 → 3    and   1 → 2  (reversed second half)
3. compare the first half with the reversed second half until the second runs out
4. (good practice) reverse the second half back to restore the input
```

**Dry run** `[1,2,2,1]`: first middle = node 2 (index 1) → second half `2 → 1` reversed `1 → 2` → compare 1=1, 2=2 → **true**.

**Complexity:** Time **O(n)**, Space **O(1)**.

**Interview note:** mention that this modifies the list temporarily. If other threads read it concurrently, that's a problem, which is why you restore it in step 4.

**Recursive alternative:** a recursive pointer comparing from the back. Elegant, but O(n) stack, and with n = 10⁵ it risks StackOverflowError in Java.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class PalindromeLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public boolean isPalindrome(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {    // slow = end of the first half
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode second = reverse(slow.next);
        boolean ok = true;
        for (ListNode p = head, q = second; q != null; p = p.next, q = q.next) {
            if (p.val != q.val) { ok = false; break; }
        }
        slow.next = reverse(second);                             // restore the input
        return ok;
    }

    private static ListNode reverse(ListNode head) {
        ListNode prev = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [1,2,2,1]
2. example 2: [1,2]
3. odd length [1,2,3,2,1]
4. edge: single [7]
5. almost [1,2,3,1]
6. [perf] 100000 nodes palindrome

</details>

---

[← Previous](../07-intersection-of-two-linked-lists/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
