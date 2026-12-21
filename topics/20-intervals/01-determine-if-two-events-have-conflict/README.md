# Determine if Two Events Have Conflict

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#2446 Determine if Two Events Have Conflict](https://leetcode.com/problems/determine-if-two-events-have-conflict/) &nbsp;·&nbsp; **Topic:** Intervals

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-summary-ranges/README.md)

## Problem

You're given two events on the same day, `event1 = [startTime1, endTime1]` and `event2 = [startTime2, endTime2]`, with times as `"HH:MM"` strings (24-hour). Both ends are **inclusive**. Return `true` if the two events have a **conflict** (any moment in common).

**Example 1**
```
Input:  event1 = ["01:15","02:00"], event2 = ["02:00","03:00"]
Output: true       (they share the moment 02:00)
```

**Example 2**
```
Input:  event1 = ["01:00","02:00"], event2 = ["01:20","03:00"]
Output: true
```

**Example 3**
```
Input:  event1 = ["10:00","11:00"], event2 = ["14:00","15:00"]
Output: false
```

**Constraints:** each event's start ≤ end; valid times "00:00" to "23:59".

## Your task

1. Open [`EventsConflict.java`](EventsConflict.java) and write your code where it says `TODO`.
2. Run it from this folder: `java EventsConflict.java` (or `./judge.sh EventsConflict` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Two closed intervals overlap if and only if each starts before (or when) the other ends.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

"HH:MM" strings with fixed width compare correctly with `compareTo`. Or convert to minutes.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Overlap test for two closed intervals.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**The rule**
```
overlap ⇔ start1 <= end2  AND  start2 <= end1
```
It's easier to think about **no** overlap: event1 ends before event2 starts, or event2 ends before event1 starts. Negate that and you get the rule.

**Comparing times:** fixed-width `"HH:MM"` strings sort the same way as the times themselves, so `a.compareTo(b) <= 0` works directly. (Safer in general: convert with `h * 60 + m`.)

**Dry run (example 1):** "01:15" <= "03:00" ✓ and "02:00" <= "02:00" ✓ → **true** (they touch at 02:00, and touching counts because the ends are inclusive).

**Complexity:** **O(1)**.

**Pitfall:** using `<` instead of `<=` misses example 1. Always check whether the endpoints are inclusive.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class EventsConflict {

    public boolean haveConflict(String[] event1, String[] event2) {
        return event1[0].compareTo(event2[1]) <= 0 && event2[0].compareTo(event1[1]) <= 0;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: touching at 02:00
2. example 2: partial overlap
3. example 3: apart
4. one inside the other
5. second before first
6. zero-length events at the same minute

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-summary-ranges/README.md)
