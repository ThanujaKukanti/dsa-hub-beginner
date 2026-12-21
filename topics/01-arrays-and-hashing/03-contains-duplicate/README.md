# Contains Duplicate

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#217 Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) &nbsp;·&nbsp; **Topic:** Arrays & Hashing

[← Previous](../02-replace-elements-with-greatest-element-on-right-side/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-valid-anagram/README.md)

## Problem

Given an integer array `nums`, return `true` if any value appears **at least twice**, and `false` if every element is distinct.

**Example 1**
```
Input:  nums = [1,2,3,1]
Output: true
```

**Example 2**
```
Input:  nums = [1,2,3,4]
Output: false
```

**Example 3**
```
Input:  nums = [1,1,1,3,3,4,3,2,4,2]
Output: true
```

**Constraints:** `1 <= nums.length <= 10^5`, `-10^9 <= nums[i] <= 10^9`

## Your task

1. Open [`ContainsDuplicate.java`](ContainsDuplicate.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ContainsDuplicate.java` (or `./judge.sh ContainsDuplicate` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Comparing every pair is O(n²), too slow for 10⁵ elements. What structure answers "have I seen this value?" in O(1)?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

`HashSet.add(x)` returns `false` if `x` was already in the set.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Seen-set**: a HashSet of values met so far. (Alternative: sort, then duplicates are neighbours.)

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Three approaches, worth saying all three in an interview:**

| Approach | Time | Extra space |
|---|---|---|
| Compare all pairs | O(n²) | O(1) |
| Sort, then check `nums[i] == nums[i-1]` | O(n log n) | O(1)–O(log n) (sort's own stack) |
| **HashSet** | **O(n)** | O(n) |

**HashSet algorithm**
```
seen = {}
for x in nums:
    if x in seen: return true
    seen.add(x)
return false
```
`seen.add(x)` returns false when `x` is already present, so one call does both the check and the insert.

**Dry run** `[1,2,3,1]`: add 1 ✓, add 2 ✓, add 3 ✓, add 1 ✗ → `true`.

**Complexity:** Time **O(n)** average, Space **O(n)**.

**Trade-off talk:** if memory is tight (or the interviewer says "no extra space"), sorting is the answer, but it modifies the input (or costs a copy).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            if (!seen.add(x)) return true;
        }
        return false;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 8 tests check</b></summary>

1. example 1: [1,2,3,1]
2. example 2: [1,2,3,4]
3. example 3: many duplicates
4. edge: single element
5. negatives and zero [-1,0,-1]
6. extremes [-1e9, 1e9]
7. [perf] n=1000000 all distinct (needs O(n) or O(n log n))
8. [perf] n=1000001 duplicate at the very end

</details>

---

[← Previous](../02-replace-elements-with-greatest-element-on-right-side/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-valid-anagram/README.md)
