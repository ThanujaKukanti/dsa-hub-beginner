# First Bad Version

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#278 First Bad Version](https://leetcode.com/problems/first-bad-version/) &nbsp;·&nbsp; **Topic:** Binary Search

[← Previous](../03-find-smallest-letter-greater-than-target/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-sqrtx/README.md)

## Problem

You have versions `1, 2, ..., n` of a product. One version is bad, and every version **after** a bad one is also bad. Find the **first** bad version.

You have an API `boolean isBadVersion(int version)`. Minimise the number of calls to it.

**Example 1**
```
Input:  n = 5, bad = 4
Output: 4
isBadVersion(3) -> false, isBadVersion(5) -> true, isBadVersion(4) -> true
```

**Example 2**
```
Input:  n = 1, bad = 1
Output: 1
```

**Constraints:** `1 <= bad <= n <= 2^31 - 1`

*(In this file, `isBadVersion` is provided as a method of the class, like LeetCode's `VersionControl` parent class.)*

## Your task

1. Open [`FirstBadVersion.java`](FirstBadVersion.java) and write your code where it says `TODO`.
2. Run it from this folder: `java FirstBadVersion.java` (or `./judge.sh FirstBadVersion` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

The versions look like `good good good BAD BAD BAD`. You're looking for a boundary.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

"First true" template over `[1, n]`. Careful: `n` can be 2³¹ − 1, so `lo + hi` overflows.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**First true of a black-box predicate** (boundary binary search).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Linear scan:** call `isBadVersion(1), (2), …` → up to n ≈ 2·10⁹ calls. Way too slow (the [perf] test enforces it).

**Binary search for the boundary**
```
lo = 1, hi = n
while lo < hi:
    mid = lo + (hi - lo) / 2
    if isBadVersion(mid): hi = mid       // mid might be the first bad one
    else: lo = mid + 1                   // first bad is after mid
return lo
```

**Dry run** n=5, bad=4: lo=1 hi=5 → mid=3 good → lo=4 → mid=4 bad → hi=4 → lo==hi → **4**.

**Complexity:** **O(log n)** calls (~31 for n = 2³¹ − 1), Space **O(1)**.

**The overflow trap:** with `lo = hi = 2³¹ − 1` region, `(lo + hi) / 2` becomes negative and the loop misbehaves. A test here uses n = 2³¹ − 1.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class FirstBadVersion {

    // ---- provided by LeetCode (do not change) ----
    int bad;
    long calls = 0;
    boolean isBadVersion(int version) { calls++; return version >= bad; }
    // ----------------------------------------------

    public int firstBadVersion(int n) {
        int lo = 1, hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (isBadVersion(mid)) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: n=5, bad=4
2. example 2: n=1, bad=1
3. first version is bad
4. last version is bad
5. [perf] n=2^31-1, bad=2^31-1 (overflow + O(log n))
6. [perf] n=2^31-1, bad=1702766719
7. uses at most 32 API calls

</details>

---

[← Previous](../03-find-smallest-letter-greater-than-target/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../05-sqrtx/README.md)
