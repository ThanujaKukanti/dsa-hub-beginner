# 20 · Intervals — Concept

An interval is a range `[start, end]`: a meeting, a booking, a time range, a segment of a number line. Interval problems are about **overlap**: detecting it, merging it, counting it, or avoiding it.

---

## When do two intervals overlap?

```
a: [a.start ──────── a.end]
b:          [b.start ─────────── b.end]
```
Closed intervals `[s, e]` overlap **iff**
```
a.start <= b.end  AND  b.start <= a.end
```
Equivalently: they **don't** overlap iff one ends before the other starts.

The six possible arrangements (just remember the rule above):
```
1) a before b        [a]   [b]          no overlap
2) a overlaps start  [a  [ ]  b]        overlap
3) a contains b      [a [b] ]           overlap
4) b contains a      [b [a] ]           overlap
5) b overlaps start  [b  [ ]  a]        overlap
6) b before a        [b]   [a]          no overlap
```

> ⚠️ **Closed vs half-open:** `[1,2]` and `[2,3]` overlap at 2 if both ends are inclusive, but meetings `[1,2)` and `[2,3)` don't conflict. Always check which one the problem means (`<=` vs `<`).

## Merging two overlapping intervals

```
merged = [min(a.start, b.start), max(a.end, b.end)]
```

## The universal first step: sort

```java
Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0]));   // by start
```
After sorting by start, an interval can only overlap with the **previous merged** interval, not with anything earlier. That turns O(n²) pair checks into one O(n) sweep.

| Sort by | Used for |
|---|---|
| start | merging, inserting, "can attend all meetings" |
| end | maximum non-overlapping set (greedy), minimum arrows |

## Basic implementation: merge all overlapping intervals

```java
static int[][] merge(int[][] intervals) {
    Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0]));
    List<int[]> out = new ArrayList<>();
    for (int[] cur : intervals) {
        if (out.isEmpty() || out.get(out.size() - 1)[1] < cur[0]) {
            out.add(cur.clone());                        // no overlap: start a new block
        } else {
            int[] last = out.get(out.size() - 1);        // overlap: extend the last block
            last[1] = Math.max(last[1], cur[1]);
        }
    }
    return out.toArray(new int[0][]);
}
```
```
[[1,3],[2,6],[8,10],[15,18]]  →  [[1,6],[8,10],[15,18]]
  └──┴─ overlap → merged
```

## Sweep line (preview)

Turn each interval into two events, `(start, +1)` and `(end, −1)`. Sort the events and scan: the running sum = number of active intervals. Its maximum = rooms needed (*Meeting Rooms II*, Level 2).
```
time:   1  2  3  4  5  6
[1,4]   +1       −1
[2,6]      +1          −1
[3,5]         +1    −1
active: 1  2  3  2  1  0     → max 3 rooms
```

## Number ranges as intervals

A sorted list of integers can be seen as intervals of consecutive numbers: `[0,1,2,4,5,7]` → `0→2, 4→5, 7`. That's *Summary Ranges*.

---

Next: [patterns.md](patterns.md)
