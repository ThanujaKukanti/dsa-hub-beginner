# 19 · Greedy — Patterns & Cheat Sheet

**Signals:** "maximum number of …", "minimum number of …", "can you …", choices that look independent, sorting seems natural, n up to 10⁵ (no room for DP over pairs).

```mermaid
flowchart TD
    A{Greedy?} --> B[Try small counterexamples first]
    B -->|greedy survives| C{Which shape?}
    B -->|greedy fails| X[Use DP or search instead]
    C --> D[Sort, then match smallest-fit]
    C --> E[Scan and decide, keep a state]
    C --> F[Sort by value per unit, take best first]
    C --> G[Sort by end, keep non-overlapping]
    D --> D1[Assign Cookies]
    E --> E1[Lemonade Change, Can Place Flowers]
    F --> F1[Maximum Units on a Truck]
    G --> G1[Intervals: topic 20]
```

---

## Pattern 1 · Sort both sides, match the smallest fit

```
g = [1,2,3], s = [1,1]  → sorted → child 1 gets cookie 1, child 2 needs 2, cookie 1 too small → 1 content
```
Two pointers over sorted arrays. Problems: *Assign Cookies*. Level 2: *Boats to Save People*.

## Pattern 2 · Scan and decide with a small state

Keep just enough state (counts, last position) to make each decision locally:
- *Lemonade Change*: keep counts of $5 and $10 bills. For $20, prefer giving **$10 + $5** (keeps $5s, which are more flexible).
- *Can Place Flowers*: plant whenever the spot and both neighbours are empty. Planting as early as possible never blocks a better arrangement.

## Pattern 3 · Best value per unit first (fractional / box knapsack)

When items are **divisible**, or come in units that can be taken one by one with the same value, take the highest value-per-unit first.
```
boxTypes [[1,3],[2,2],[3,1]] (count, units each), truck 4 → take 1×3, 2×2, 1×1 = 8
```
Problems: *Maximum Units on a Truck*. ⚠️ 0/1 knapsack (indivisible items with different weights) is **not** greedy, it's DP.

## Pattern 4 · Earliest end first (intervals)

Covered in topic 20. Level 2: *Non-overlapping Intervals*, *Minimum Arrows*.

## Pattern 5 · Track the farthest reach (Level 2 preview)

*Jump Game*: keep `maxReach`; if `i > maxReach` you're stuck.

## Coming in Level 2 / 3

- Jump Game I/II, Gas Station, Hand of Straights, Partition Labels
- Merge Triplets, Valid Parenthesis String (greedy range of open counts)
- Task Scheduler (counting), Candy (two passes)
- IPO, Course Schedule III (greedy + heap, Level 3)

## Cheat sheet: before you trust a greedy

```
[ ] Tried 2-4 element counterexamples (including ties)?
[ ] Can you state the exchange argument in one sentence?
[ ] Is the sort key right? (end time vs start time, ratio vs value)
[ ] Does a DP solution exist? If greedy fails, fall back to it.
```
