# 10 · Sorting — Patterns & Cheat Sheet

**Signals:** "sorted order", "closest pair", "minimum difference", "order by a custom rule", "rearrange", "values in a small range".

```mermaid
flowchart TD
    A{Need sorted order?} -->|values small, e.g. 0..1000| C[Counting sort O n+k]
    A -->|general| B[Arrays.sort O n log n]
    A -->|only a partition<br/>evens/odds, 0s/1s| P[Two-pointer partition O n]
    A -->|only the k-th / top k| Q[Quickselect or heap<br/>Level 2]
    B --> D{Custom order?}
    D -->|yes| E[Comparator, or map ranks]
```

---

## Pattern 1 · Partition in place (no full sort needed)

```
evens first:   [3 1 2 4]
                L     R      L is odd, R is even → swap → [4 1 2 3]
```
O(n), O(1) space, not stable. Problems: *Sort Array By Parity*. Level 2: *Sort Colors* (3-way partition).

## Pattern 2 · Sort a copy and compare positions

"How many elements are out of place?" → compare with the sorted version. With small values, use counting sort to make it O(n + k).
Problems: *Height Checker*.

## Pattern 3 · Custom order via a rank map / counting

Sort by "position in another list", then the rest ascending: give each value a **rank**, or count occurrences and output in the required order.
```
arr2 = [2,1,4]      order: 2s, then 1s, then 4s, then the rest sorted
```
Problems: *Relative Sort Array*.

## Pattern 4 · Sort, then scan adjacent pairs

After sorting, the closest pair is always **adjacent**. One pass over neighbours replaces checking all O(n²) pairs.
```
[4 2 1 3] → sort → [1 2 3 4] → diffs 1,1,1 → min 1 → pairs [1,2],[2,3],[3,4]
```
Problems: *Minimum Absolute Difference*. Also: duplicates after sorting are adjacent; meeting rooms (topic 20).

## Pattern 5 · Sort + two pointers / binary search / greedy

Sorting unlocks other patterns: Two Sum II, 3Sum (Level 2), Assign Cookies (topic 19), merge intervals (topic 20).

## Coming in Level 2 / 3

- Sort Colors (Dutch national flag), Largest Number (custom string comparator)
- Kth Largest Element: **quickselect** O(n) average
- Sort an Array: implement merge/heap sort yourself
- Cyclic sort (values 1..n placed at index value−1): First Missing Positive
- Merge-sort counting: inversions, Count of Smaller Numbers After Self (Level 3)
- Bucket sort: Top K Frequent, Maximum Gap

## Cheat sheet

```java
Arrays.sort(a);                                   // int[] ascending
Arrays.sort(a, from, to);                         // part of an array
Integer[] b = ...; Arrays.sort(b, Collections.reverseOrder());
Arrays.sort(pairs, (x, y) -> x[0] != y[0] ? Integer.compare(x[0], y[0]) : Integer.compare(x[1], y[1]));
Collections.sort(list);  list.sort(null);
```

| If n is… | and values are… | use |
|---|---|---|
| any | arbitrary | `Arrays.sort`: O(n log n) |
| any | ints in [0, k], k ≤ ~10⁶ | counting sort: O(n + k) |
| tiny (≤ 20) | anything | insertion sort is fine |
| huge, only top k needed | arbitrary | heap O(n log k) / quickselect |

**Common bugs:** comparator overflow (`a - b`) · sorting `int[]` with a comparator (needs `Integer[]`) · forgetting that sorting destroys original indices (sort indices or pairs instead).
