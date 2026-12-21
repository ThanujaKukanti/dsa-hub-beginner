# Time Needed to Buy Tickets

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#2073 Time Needed to Buy Tickets](https://leetcode.com/problems/time-needed-to-buy-tickets/) &nbsp;·&nbsp; **Topic:** Queue & Deque

[← Previous](../02-number-of-recent-calls/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-number-of-students-unable-to-eat-lunch/README.md)

## Problem

`n` people stand in a line to buy tickets; person `i` wants `tickets[i]` tickets. Each person takes **1 second** to buy **one** ticket, then goes to the **back** of the line (or leaves if they have all their tickets).

Return the time it takes for the person at position `k` (0-indexed) to finish buying their tickets.

**Example 1**
```
Input:  tickets = [2,3,2], k = 2
Output: 6
Line: [2,3,2] → [3,2,1] → [2,1,2] → [1,2,1] → [2,1] → [1,1] → person k done after 6 seconds
```

**Example 2**
```
Input:  tickets = [5,1,1,1], k = 0
Output: 8
```

**Constraints:** `1 <= n <= 100`, `1 <= tickets[i] <= 100`, `0 <= k < n`

## Your task

1. Open [`TimeNeededToBuyTickets.java`](TimeNeededToBuyTickets.java) and write your code where it says `TODO`.
2. Run it from this folder: `java TimeNeededToBuyTickets.java` (or `./judge.sh TimeNeededToBuyTickets` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

You can simulate with a queue of indices. Can you compute how many tickets each person buys before person k finishes, without simulating?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

People **before** k (i ≤ k) buy `min(tickets[i], tickets[k])`. People **after** k buy `min(tickets[i], tickets[k] - 1)`, because k finishes before their last turn in that round.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Round-robin simulation** → counting shortcut.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Simulation (queue):** put indices in a queue; poll, decrement, add 1 second; if k reaches 0 → return; else re-queue if tickets remain. Time **O(sum of tickets)** ≤ 10⁴, fine here.

**Counting (O(n))**

Person k needs `tickets[k]` rounds. Count everyone's purchases until k's last purchase:
- `i < k` stands before k: in each of those rounds they buy before k → `min(tickets[i], tickets[k])`
- `i == k`: `tickets[k]`
- `i > k` stands after k: in the final round k finishes before they buy → `min(tickets[i], tickets[k] − 1)`

**Dry run** `[2,3,2]`, k=2 (needs 2): i=0 → min(2,2)=2, i=1 → min(3,2)=2, i=2 → 2 → total **6** ✓.
`[5,1,1,1]`, k=0 (needs 5): i=0 → 5; i=1..3 → min(1,4)=1 each → **8** ✓.

**Complexity:** Time **O(n)**, Space **O(1)**.

**Interview tip:** give the simulation first (it's obviously correct), then derive the formula. Interviewers love seeing you turn a simulation into math.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class TimeNeededToBuyTickets {

    public int timeRequiredToBuy(int[] tickets, int k) {
        int time = 0;
        for (int i = 0; i < tickets.length; i++) {
            if (i <= k) time += Math.min(tickets[i], tickets[k]);
            else time += Math.min(tickets[i], tickets[k] - 1);
        }
        return time;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [2,3,2], k=2
2. example 2: [5,1,1,1], k=0
3. edge: single person
4. k wants 1 ticket, first in line
5. k last in line
6. all 100s, k in the middle

</details>

---

[← Previous](../02-number-of-recent-calls/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-number-of-students-unable-to-eat-lunch/README.md)
