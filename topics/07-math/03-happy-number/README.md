# Happy Number

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#202 Happy Number](https://leetcode.com/problems/happy-number/) &nbsp;·&nbsp; **Topic:** Math & Number Tricks

[← Previous](../02-plus-one/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-excel-sheet-column-number/README.md)

## Problem

A **happy number** is defined by this process: starting with a positive integer, replace it with the **sum of the squares of its digits**, and repeat. If the process reaches `1`, the number is happy. If it loops forever in a cycle that doesn't include 1, it isn't.

Return `true` if `n` is happy.

**Example 1**
```
Input:  n = 19
Output: true
1² + 9² = 82 → 8² + 2² = 68 → 6² + 8² = 100 → 1² + 0² + 0² = 1
```

**Example 2**
```
Input:  n = 2
Output: false      (2 → 4 → 16 → 37 → 58 → 89 → 145 → 42 → 20 → 4 → ... cycle)
```

**Constraints:** `1 <= n <= 2^31 - 1`

## Your task

1. Open [`HappyNumber.java`](HappyNumber.java) and write your code where it says `TODO`.
2. Run it from this folder: `java HappyNumber.java` (or `./judge.sh HappyNumber` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

The sequence either reaches 1 or repeats a number. How do you detect "I've seen this number before"?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

A HashSet works. For O(1) memory, use two pointers moving at different speeds (Floyd's cycle detection).

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Cycle detection in a number sequence**: HashSet, or Floyd's tortoise and hare.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Why can't it grow forever?** For a number with d digits, the next value is at most 81·d. For d ≥ 4 that's much smaller than the number itself, so values quickly drop below 1000 and stay bounded. A bounded sequence must eventually repeat.

**Approach 1: HashSet**
```
seen = {}
while n != 1 and n not in seen:
    seen.add(n); n = next(n)
return n == 1
```
O(log n) per step; Space O(k) for k distinct values (small).

**Approach 2: Floyd (O(1) space)**
```
slow = n, fast = next(n)
while fast != 1 and slow != fast:
    slow = next(slow)
    fast = next(next(fast))
return fast == 1
```
If 1 is reached, fast gets there first (1 → 1 forever). Otherwise fast laps slow inside the cycle and they meet.

**Complexity:** Time **O(log n)** in practice (each step costs O(digits), and the number of steps is small). Space **O(1)** with Floyd.

**Connection:** this is the exact same algorithm as *Linked List Cycle* (topic 12): `next(n)` plays the role of `node.next`.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class HappyNumber {

    private static int next(int n) {
        int sum = 0;
        while (n > 0) {
            int d = n % 10;
            sum += d * d;
            n /= 10;
        }
        return sum;
    }

    public boolean isHappy(int n) {
        int slow = n, fast = next(n);
        while (fast != 1 && slow != fast) {
            slow = next(slow);
            fast = next(next(fast));
        }
        return fast == 1;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: 19
2. example 2: 2
3. edge: 1
4. 7 is happy
5. 4 is in the unhappy cycle
6. big: 2147483647
7. 1111111 (seven 1s -> 7 -> happy)

</details>

---

[← Previous](../02-plus-one/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-excel-sheet-column-number/README.md)
