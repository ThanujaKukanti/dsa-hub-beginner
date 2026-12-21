# Find Smallest Letter Greater Than Target

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#744 Find Smallest Letter Greater Than Target](https://leetcode.com/problems/find-smallest-letter-greater-than-target/) &nbsp;·&nbsp; **Topic:** Binary Search

[← Previous](../02-search-insert-position/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-first-bad-version/README.md)

## Problem

You're given a character array `letters` sorted in non-decreasing order (it has at least two different letters) and a character `target`. Return the smallest character in `letters` that is **strictly greater** than `target`. If there is none, return the **first** character of `letters` (the list wraps around).

**Example 1**
```
Input:  letters = ['c','f','j'], target = 'a'
Output: 'c'
```

**Example 2**
```
Input:  letters = ['c','f','j'], target = 'c'
Output: 'f'
```

**Example 3**
```
Input:  letters = ['x','x','y','y'], target = 'z'
Output: 'x'        (nothing greater → wrap to the first)
```

**Constraints:** `2 <= letters.length <= 10^4`, lowercase letters, sorted.

## Your task

1. Open [`NextGreatestLetter.java`](NextGreatestLetter.java) and write your code where it says `TODO`.
2. Run it from this folder: `java NextGreatestLetter.java` (or `./judge.sh NextGreatestLetter` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

This is an **upper bound**: the first index whose letter is `> target` (strictly).

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

If that index equals `letters.length`, wrap around to index 0 (`idx % n`).

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Upper bound** (first element strictly greater) + wrap-around.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
lo = 0, hi = n
while lo < hi:
    mid = (lo + hi) >>> 1
    if letters[mid] > target: hi = mid
    else: lo = mid + 1          // <= target is never the answer
return letters[lo % n]
```

**Dry run** `['c','f','j']`, target `'c'`: predicate `> 'c'` → F T T → index 1 → **'f'**.
With duplicates `['e','e','e','n']`, target `'e'` → F F F T → **'n'**. Using `>=` here would wrongly return 'e'.

**Complexity:** Time **O(log n)**, Space **O(1)**.

**Lower vs upper bound in one line:** lower bound = first `>= target`, upper bound = first `> target`. The only difference is the comparison. Draw the F/T row to pick the right one.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class NextGreatestLetter {

    public char nextGreatestLetter(char[] letters, char target) {
        int lo = 0, hi = letters.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (letters[mid] > target) hi = mid;
            else lo = mid + 1;
        }
        return letters[lo % letters.length];
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: target a
2. example 2: target c
3. example 3: wrap around
4. duplicates of target
5. target between letters
6. target equals last -> wrap

</details>

---

[← Previous](../02-search-insert-position/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-first-bad-version/README.md)
