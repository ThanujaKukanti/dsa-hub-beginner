# Contains Duplicate II

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#219 Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) &nbsp;·&nbsp; **Topic:** Sliding Window

[← Previous](../02-substrings-of-size-three-with-distinct-characters/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-best-time-to-buy-and-sell-stock/README.md)

## Problem

Given an integer array `nums` and an integer `k`, return `true` if there are two **distinct indices** `i` and `j` with `nums[i] == nums[j]` and `abs(i - j) <= k`.

**Example 1**
```
Input:  nums = [1,2,3,1], k = 3
Output: true
```

**Example 2**
```
Input:  nums = [1,0,1,1], k = 1
Output: true
```

**Example 3**
```
Input:  nums = [1,2,3,1,2,3], k = 2
Output: false
```

**Constraints:** `1 <= n <= 10^5`, `-10^9 <= nums[i] <= 10^9`, `0 <= k <= 10^5`

## Your task

1. Open [`ContainsDuplicateII.java`](ContainsDuplicateII.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ContainsDuplicateII.java` (or `./judge.sh ContainsDuplicateII` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

For index `i`, you only care about the previous `k` elements. Keep exactly those in a set.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Alternatively, store each value's **last index** in a HashMap and compare distances.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Sliding window as a HashSet** (only the last k elements are kept).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: window set**
```
window = {}
for i in 0..n-1:
    if nums[i] in window: return true
    window.add(nums[i])
    if window.size() > k: window.remove(nums[i-k])   // keep only the last k
return false
```
When we test `nums[i]`, the set holds exactly `nums[i-k..i-1]`, the elements within distance k.

**Approach 2: last index map**
```
last = {}
for i: if nums[i] in last and i - last[nums[i]] <= k: return true
       last[nums[i]] = i
```

**Dry run (set)** `[1,2,3,1,2,3]`, k=2: window {1,2} → 3 not in, add, remove 1 → {2,3} → 1 not in... → never found → **false**.

**Complexity:** Time **O(n)**; Space **O(min(n, k))** for the set version, O(n) for the map version.

**Edge case:** `k = 0` → distinct indices can't have distance 0 → always false. The set version handles it (it's emptied right after each add).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ContainsDuplicateII {

    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> window = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (!window.add(nums[i])) return true;
            if (window.size() > k) window.remove(nums[i - k]);
        }
        return false;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 8 tests check</b></summary>

1. example 1: [1,2,3,1], k=3
2. example 2: [1,0,1,1], k=1
3. example 3: [1,2,3,1,2,3], k=2
4. edge: k=0
5. distance exactly k: [5,1,2,5], k=3
6. distance k+1: [5,1,2,3,5], k=3
7. [perf] n=1000000, k=499999 (no hit, needs O(n))
8. [perf] n=1000000, k=500000 (hit)

</details>

---

[← Previous](../02-substrings-of-size-three-with-distinct-characters/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-best-time-to-buy-and-sell-stock/README.md)
