# Find the Highest Altitude

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1732 Find the Highest Altitude](https://leetcode.com/problems/find-the-highest-altitude/) &nbsp;·&nbsp; **Topic:** Prefix Sum

[← Previous](../01-running-sum-of-1d-array/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-find-pivot-index/README.md)

## Problem

A biker starts at altitude `0`. You're given `gain`, where `gain[i]` is the net altitude change between point `i` and point `i + 1`. Return the **highest altitude** reached at any point (including the start).

**Example 1**
```
Input:  gain = [-5,1,5,0,-7]
Output: 1          (altitudes: 0, -5, -4, 1, 1, -6)
```

**Example 2**
```
Input:  gain = [-4,-3,-2,-1,4,3,2]
Output: 0          (altitudes: 0, -4, -7, -9, -10, -6, -3, -1)
```

**Constraints:** `1 <= gain.length <= 100`, `-100 <= gain[i] <= 100`

## Your task

1. Open [`HighestAltitude.java`](HighestAltitude.java) and write your code where it says `TODO`.
2. Run it from this folder: `java HighestAltitude.java` (or `./judge.sh HighestAltitude` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Altitude at point i+1 = altitude at point i + gain[i]. Track the running altitude and its maximum.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Don't forget the starting point (altitude 0) when taking the max.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Running total + running maximum** (prefix sum without storing the array).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
alt = 0, best = 0          // best starts at 0: the start point counts
for g in gain:
    alt += g
    best = max(best, alt)
return best
```

**Dry run** `[-5,1,5,0,-7]`: alt −5, −4, 1, 1, −6 → best **1**.

**Complexity:** Time **O(n)**, Space **O(1)**: we never store the whole prefix array, only what we need.

**Pitfall:** initialising `best = gain[0]` or `Integer.MIN_VALUE` forgets the start. If every gain is negative, the answer is **0**.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class HighestAltitude {

    public int largestAltitude(int[] gain) {
        int alt = 0, best = 0;
        for (int g : gain) {
            alt += g;
            best = Math.max(best, alt);
        }
        return best;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [-5,1,5,0,-7]
2. example 2: start is highest
3. always climbing [1,2,3]
4. edge: single negative [-100]
5. peak in the middle [10,-3,5,-20]

</details>

---

[← Previous](../01-running-sum-of-1d-array/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-find-pivot-index/README.md)
