# 03 · Two Pointers — Patterns & Cheat Sheet

**Signals:** "sorted array", "in place", "O(1) extra space", "reverse", "palindrome", "merge", "pair / triplet with sum", "remove duplicates".

```mermaid
flowchart TD
    A{What do the pointers do?} --> B[Start at both ends,<br/>move inward]
    A --> C[Both start at the left,<br/>one reads, one writes]
    A --> D[One pointer per input]
    B --> B1[Reverse String<br/>Valid Palindrome<br/>Squares of Sorted Array]
    C --> C1[Move Zeroes<br/>Remove Duplicates]
    D --> D1[Merge Sorted Array<br/>Is Subsequence]
```

---

## Pattern 1 · Swap from both ends

```
[h][e][l][l][o]      swap(L,R), L++, R--
 L           R
[o][e][l][l][h]
    L     R
[o][l][l][e][h]      stop when L >= R
```
```java
for (int l = 0, r = n - 1; l < r; l++, r--) { char t = s[l]; s[l] = s[r]; s[r] = t; }
```
Problem: *Reverse String*.

## Pattern 2 · Compare from both ends, skipping junk

```java
while (l < r) {
    while (l < r && !valid(s[l])) l++;
    while (l < r && !valid(s[r])) r--;
    if (normalize(s[l]) != normalize(s[r])) return false;
    l++; r--;
}
```
Problem: *Valid Palindrome*. **Watch:** keep `l < r` inside the inner skips too.

## Pattern 3 · Pick the bigger end, fill from the back

When the largest values sit at the **ends** (e.g. squares of a sorted array that has negatives), compare the ends and write the winner into the result **from the back**.

```
nums:    [-4] [-1] [0] [3] [10]
squares:  16    1   0   9  100
           L                R     100 > 16 → result[4] = 100, R--
           L            R         16 > 9   → result[3] = 16,  L++
```
Problem: *Squares of a Sorted Array*.

## Pattern 4 · Reader / writer (stable compaction)

```
[0][1][0][3][12]          w = where the next non-zero goes
 w  r  → copy 1 to w, w++ ...  then fill the rest with 0
[1][3][12][0][0]
```
Problem: *Move Zeroes*. Same template: Remove Element, Remove Duplicates from Sorted Array.

## Pattern 5 · Merge from the back (in-place merge)

If the destination array has free space **at the end**, merge from the end so you never overwrite unread data.

```
nums1: [1][2][3][_][_][_]   nums2: [2][5][6]
              i        k               j
compare 3 vs 6 → put 6 at k ...
```
Problem: *Merge Sorted Array*.

## Pattern 6 · Subsequence matching (greedy pointer)

Pointer `i` on the short string only moves on a match; pointer `j` always moves on the long string.
```
s = "abc"   t = "ahbgdc"
     i           j → a matches (i++), h, b matches, g, d, c matches → i == 3 → true
```
Problem: *Is Subsequence*.

## Coming in Level 2 / 3

- **Two Sum II** (sorted pair-sum), **3Sum** / **4Sum** (sort + fix one + two pointers)
- **Container With Most Water** (move the shorter side)
- **Dutch National Flag** / Sort Colors (3 pointers)
- **Fast & slow pointers on linked lists** (cycle, middle: topic 12)
- **Trapping Rain Water** (two pointers with running maxima, Level 3)

## Cheat sheet

| Shape | Loop condition | Typical move |
|---|---|---|
| opposite ends | `while (l < r)` | compare → move one or both |
| reader / writer | `for r in 0..n-1` | `if keep: a[w++] = a[r]` |
| merge | `while (i < n && j < m)` | take the smaller, then drain leftovers |
| merge from back | `while (j >= 0)` | write the larger at `k--` |

**Common bugs:** `l <= r` vs `l < r` (the middle element of an odd-length palindrome needs no check) · forgetting the leftover elements after a merge · inner skip loops running past the other pointer.
