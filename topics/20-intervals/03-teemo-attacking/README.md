# Teemo Attacking

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#495 Teemo Attacking](https://leetcode.com/problems/teemo-attacking/) &nbsp;·&nbsp; **Topic:** Intervals

[← Previous](../02-summary-ranges/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Teemo attacks Ashe at the times in the sorted array `timeSeries`. An attack at time `t` poisons Ashe for the inclusive interval `[t, t + duration - 1]`. If a new attack lands while she's still poisoned, the timer **resets**: the poison now ends `duration` seconds after the new attack.

Return the **total** number of seconds Ashe is poisoned.

**Example 1**
```
Input:  timeSeries = [1,4], duration = 2
Output: 4          (poisoned during seconds 1,2 and 4,5)
```

**Example 2**
```
Input:  timeSeries = [1,2], duration = 2
Output: 3          (seconds 1,2, then reset at 2 → 2,3 → union is 1,2,3)
```

**Constraints:** `1 <= timeSeries.length <= 10^4`, `0 <= timeSeries[i], duration <= 10^7`, sorted non-decreasing.

## Your task

1. Open [`TeemoAttacking.java`](TeemoAttacking.java) and write your code where it says `TODO`.
2. Run it from this folder: `java TeemoAttacking.java` (or `./judge.sh TeemoAttacking` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Each attack's poison lasts `duration`, unless the next attack comes sooner. How much does each attack actually add?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

For each attack except the last: add `min(duration, next - current)`. The last attack adds the full `duration`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Total covered length of sorted intervals** (union without explicit merging).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Intervals view:** each attack is the interval `[t, t + duration)`. We want the total length of their **union**. Since attacks are sorted, each interval can only overlap the next one, and only its first `next − t` seconds count before the next attack takes over.

**Algorithm**
```
total = 0
for i in 0..n-2:
    total += min(duration, timeSeries[i+1] - timeSeries[i])
total += duration          // the last attack runs to completion
```

**Dry run** `[1,2]`, d=2: min(2, 1) = 1, then + 2 → **3**.

**Complexity:** Time **O(n)**, Space **O(1)**.

**Overflow check:** up to 10⁴ attacks × 10⁷ = 10¹¹ in the worst case? No: the union length is bounded by (last time − first time) + duration ≤ 2·10⁷, which fits in an int.

**Edge case:** duration = 0 → 0.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class TeemoAttacking {

    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int total = 0;
        for (int i = 0; i + 1 < timeSeries.length; i++) {
            total += Math.min(duration, timeSeries[i + 1] - timeSeries[i]);
        }
        return total + duration;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [1,4], d=2
2. example 2: [1,2], d=2
3. single attack
4. duration 0
5. same-time attacks [1,1,1], d=3
6. 10^4 attacks, d=10^7

</details>

---

[← Previous](../02-summary-ranges/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
