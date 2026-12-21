# Majority Element

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#169 Majority Element](https://leetcode.com/problems/majority-element/) &nbsp;·&nbsp; **Topic:** Arrays & Hashing

[← Previous](../05-two-sum/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Given an array `nums` of size `n`, return the **majority element**: the element that appears **more than ⌊n / 2⌋ times**. You may assume it always exists.

**Example 1**
```
Input:  nums = [3,2,3]
Output: 3
```

**Example 2**
```
Input:  nums = [2,2,1,1,1,2,2]
Output: 2
```

**Constraints:** `1 <= n <= 5 * 10^4`, `-10^9 <= nums[i] <= 10^9`

**Follow-up:** solve it in O(n) time and O(1) extra space.

## Your task

1. Open [`MajorityElement.java`](MajorityElement.java) and write your code where it says `TODO`.
2. Run it from this folder: `java MajorityElement.java` (or `./judge.sh MajorityElement` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

A HashMap of counts gives O(n) time and O(n) space. For the follow-up, think about "pairing off" different values.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Boyer-Moore voting: keep a candidate and a counter. Same value → +1, different → −1, counter at 0 → take the current value as the new candidate.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Frequency counting** (simple) → **Boyer-Moore voting** (optimal space).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: HashMap counts.** Count everything and return the value with count > n/2. O(n) time, **O(n)** space.

**Approach 2: sort.** The majority value must occupy the middle index `n/2`. O(n log n) time.

**Approach 3: Boyer-Moore voting (O(n) time, O(1) space)**

Think of it as a fight: each element of a different value "cancels" one vote of the current candidate. Since the majority has **more than half** the elements, it can't be fully cancelled by all the others combined.

```
nums:       2  2  1  1  1  2  2
candidate:  2  2  2  2  1  1  2
count:      1  2  1  0  1  0  1   → candidate 2 ✓
```

```
candidate = 0, count = 0
for x in nums:
    if count == 0: candidate = x
    count += (x == candidate) ? 1 : -1
return candidate
```

**Complexity:** Time **O(n)**, Space **O(1)**.

**Caveat:** the algorithm assumes a majority exists. If it might not, do a second pass to verify the candidate's count is > n/2.

**Follow-up (Level 2):** *Majority Element II* (> n/3) uses two candidates and two counters.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class MajorityElement {

    public int majorityElement(int[] nums) {
        int candidate = 0, count = 0;
        for (int x : nums) {
            if (count == 0) candidate = x;
            count += (x == candidate) ? 1 : -1;
        }
        return candidate;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [3,2,3]
2. example 2: [2,2,1,1,1,2,2]
3. edge: single [9]
4. negatives [-1,-1,5]
5. majority at the end [1,2,3,3,3]
6. [perf] n=1000001 alternating (needs O(n))

</details>

---

[← Previous](../05-two-sum/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
