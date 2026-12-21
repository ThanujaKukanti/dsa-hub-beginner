# Replace Elements with Greatest Element on Right Side

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1299 Replace Elements with Greatest Element on Right Side](https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/) &nbsp;·&nbsp; **Topic:** Arrays & Hashing

[← Previous](../01-concatenation-of-array/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-contains-duplicate/README.md)

## Problem

Given an array `arr`, replace every element with the **greatest element among the elements to its right**, and replace the last element with `-1`. Return the array.

**Example 1**
```
Input:  arr = [17,18,5,4,6,1]
Output: [18,6,6,6,1,-1]
Explanation:
- index 0 → greatest to its right is 18 (index 1)
- index 1 → greatest to its right is 6 (index 4)
- index 2 → 6, index 3 → 6, index 4 → 1, index 5 → -1 (nothing to its right)
```

**Example 2**
```
Input:  arr = [400]
Output: [-1]
```

**Constraints:** `1 <= arr.length <= 10^4`, `1 <= arr[i] <= 10^5`

## Your task

1. Open [`ReplaceWithGreatestOnRight.java`](ReplaceWithGreatestOnRight.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ReplaceWithGreatestOnRight.java` (or `./judge.sh ReplaceWithGreatestOnRight` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

The brute force looks right from every index: O(n²). Can you reuse work between neighbouring indices?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Walk from the **right end** to the left while remembering the maximum seen so far. Be careful about the order: save the old value before overwriting it.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Traverse from the right with a running maximum** (suffix maximum).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Brute force:** for each `i`, scan `i+1..n-1` for the max → **O(n²)**. With n = 10⁴ that's 5·10⁷ steps, which would pass, but the interviewer wants better.

**Key observation:** the "greatest to the right of i" is `max(arr[i+1], greatest to the right of i+1)`. So go right to left and carry `maxRight`.

**Algorithm**
```
maxRight = -1
for i from n-1 down to 0:
    old = arr[i]
    arr[i] = maxRight          // answer for i
    maxRight = max(maxRight, old)
```

**Dry run** `[17,18,5,4,6,1]`

| i | old | arr[i] becomes | maxRight after |
|---|-----|----------------|----------------|
| 5 | 1 | -1 | 1 |
| 4 | 6 | 1 | 6 |
| 3 | 4 | 6 | 6 |
| 2 | 5 | 6 | 6 |
| 1 | 18 | 6 | 18 |
| 0 | 17 | 18 | 18 |

**Complexity:** Time **O(n)**, Space **O(1)** (done in place).

**Pitfall:** writing `arr[i] = maxRight` *before* saving `arr[i]` loses the value you need for the next step.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ReplaceWithGreatestOnRight {

    public int[] replaceElements(int[] arr) {
        int maxRight = -1;
        for (int i = arr.length - 1; i >= 0; i--) {
            int old = arr[i];
            arr[i] = maxRight;
            maxRight = Math.max(maxRight, old);
        }
        return arr;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [17,18,5,4,6,1]
2. example 2: [400]
3. increasing [1,2,3,4]
4. decreasing [4,3,2,1]
5. duplicates [5,5,5]
6. [perf] n=1000000 increasing (needs O(n))

</details>

---

[← Previous](../01-concatenation-of-array/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-contains-duplicate/README.md)
