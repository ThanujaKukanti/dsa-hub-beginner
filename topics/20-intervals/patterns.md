# 20 · Intervals — Patterns & Cheat Sheet

**Signals:** "intervals", "ranges", "meetings", "bookings", "events", "start and end time", "overlap", "merge", "free time".

```mermaid
flowchart TD
    A{Interval problem} --> B[Two intervals: overlap test]
    A --> C[Group consecutive values<br/>into ranges]
    A --> D[Union length of<br/>sorted overlapping intervals]
    A --> E[Merge / insert<br/>Level 2]
    A --> F[Max non-overlapping<br/>sort by end, Level 2]
    A --> G[Max simultaneous<br/>sweep line / heap, Level 2]
    B --> B1[Determine if Two Events Conflict]
    C --> C1[Summary Ranges]
    D --> D1[Teemo Attacking]
```

---

## Pattern 1 · Overlap test (memorise)

```java
boolean overlap = a[0] <= b[1] && b[0] <= a[1];       // closed intervals
boolean overlapOpen = a[0] < b[1] && b[0] < a[1];     // half-open [s, e)
```
Times like `"HH:MM"` compare correctly as strings (fixed width), or convert to minutes: `h * 60 + m`.
Problems: *Determine if Two Events Have Conflict*.

## Pattern 2 · Group consecutive runs into ranges

```
nums: 0 1 2 4 5 7
      └───┘ └─┘ └ (single)
→ "0->2", "4->5", "7"
```
Two pointers: `start` marks the beginning of a run; extend while `nums[i+1] == nums[i] + 1`.
Problems: *Summary Ranges*.

## Pattern 3 · Total covered length of sorted intervals

Each new interval adds only the part **not already covered**:
```
add = min(duration, nextStart − thisStart)        for each one except the last, which adds the full duration
```
Problems: *Teemo Attacking*.

## Pattern 4 · Sort by start, then merge (Level 2 ★)

The template in concept.md. Problems: *Merge Intervals*, *Insert Interval*.

## Pattern 5 · Sort by end, then keep greedily (Level 2 ★)

Max number of non-overlapping intervals (= activity selection). Problems: *Non-overlapping Intervals*, *Minimum Number of Arrows*.

## Pattern 6 · Count simultaneous intervals (Level 2 ★)

Min-heap of end times, or a sweep over start/end events. Problems: *Meeting Rooms II*, *Car Pooling*.

## Coming in Level 2 / 3

- Merge Intervals, Insert Interval, Non-overlapping Intervals, Meeting Rooms I/II
- Interval List Intersections (two pointers), My Calendar I (TreeMap)
- Minimum Interval to Include Each Query (heap + sorting queries)
- Employee Free Time, The Skyline Problem (Level 3)

## Cheat sheet

```java
Arrays.sort(iv, (x, y) -> Integer.compare(x[0], y[0]));   // by start
Arrays.sort(iv, (x, y) -> Integer.compare(x[1], y[1]));   // by end
boolean overlap = a[0] <= b[1] && b[0] <= a[1];
int[] merged = {Math.min(a[0], b[0]), Math.max(a[1], b[1])};
```

**Common bugs:** inclusive vs exclusive ends · comparator overflow (`a[0] - b[0]` with large values) · forgetting to add the last interval after the loop · mutating input arrays you still need.
