# 04 · Sliding Window — Concept

A **window** is a contiguous range `[left, right]` of an array or string. Instead of recomputing every range from scratch, we **slide** the window and update the answer with what enters and what leaves.

```
nums = [1, 12, -5, -6, 50, 3]     k = 4

window 1: [1, 12, -5, -6]          sum = 2
window 2:     [12, -5, -6, 50]     sum = 2 - 1 + 50 = 51     ← only 2 operations, not 4
window 3:         [-5, -6, 50, 3]  sum = 51 - 12 + 3 = 42
```

---

## Why it's faster

| Approach | Work per window | Total |
|---|---|---|
| recompute each window | O(k) | O(n·k) (O(n²) for variable windows) |
| slide: add the new element, remove the old one | O(1) | **O(n)** |

## Two kinds of windows

### Fixed size `k`
The window always has exactly `k` elements: add `nums[right]`, remove `nums[right - k]`.

```
 left            right
  ↓               ↓
[ a  b  c  d ] e  f          → slide →     a [ b  c  d  e ] f
  remove a                                  add e
```

### Variable size
The window **grows** on the right, and **shrinks** from the left whenever it breaks a rule (too big a sum, a duplicate character...).

```
expand right ──►       while (window invalid) shrink left ──►
[ l . . . . r ]   →    . [ l . . . r ]
```

## Basic implementation: both templates

```java
// Fixed window of size k
int sum = 0;
for (int i = 0; i < k; i++) sum += nums[i];        // first window
int best = sum;
for (int r = k; r < n; r++) {
    sum += nums[r] - nums[r - k];                  // add new, remove old
    best = Math.max(best, sum);
}

// Variable window
int left = 0;
for (int right = 0; right < n; right++) {
    add(nums[right]);                              // grow
    while (windowIsInvalid()) {                    // shrink until valid again
        remove(nums[left]);
        left++;
    }
    best = Math.max(best, right - left + 1);       // record the valid window
}
```

**Why the variable window is O(n), not O(n²):** `left` and `right` each move forward at most `n` times in total, even though there's a loop inside a loop.

## What the window keeps track of

| Question | State |
|---|---|
| sum / average | running `sum` |
| distinct / duplicates | `HashSet` or count array |
| frequency of each char | `int[26]` / `HashMap` |
| max / min in the window | monotonic deque (Level 3) |
| best price so far (stock) | running minimum (a window from the start) |

---

Next: [patterns.md](patterns.md)
