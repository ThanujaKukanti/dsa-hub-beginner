# Running Sum of 1d Array

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1480 Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/) &nbsp;·&nbsp; **Topic:** Prefix Sum

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-find-the-highest-altitude/README.md)

## Problem

Given an array `nums`, return its **running sum**, where `runningSum[i] = nums[0] + nums[1] + ... + nums[i]`.

**Example 1**
```
Input:  nums = [1,2,3,4]
Output: [1,3,6,10]
```

**Example 2**
```
Input:  nums = [3,1,2,10,1]
Output: [3,4,6,16,17]
```

**Constraints:** `1 <= nums.length <= 1000`, `-10^6 <= nums[i] <= 10^6`

## Your task

1. Open [`RunningSum.java`](RunningSum.java) and write your code where it says `TODO`.
2. Run it from this folder: `java RunningSum.java` (or `./judge.sh RunningSum` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

`runningSum[i] = runningSum[i-1] + nums[i]`. You can even store it in `nums` itself.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Prefix sum (running sum)**, the building block of the whole topic.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm (in place)**
```
for i in 1..n-1: nums[i] += nums[i-1]
return nums
```
After step `i`, `nums[i]` holds the sum of the original `nums[0..i]`, because `nums[i-1]` already holds the sum up to `i-1`.

**Dry run** `[1,2,3,4]` → `[1,3,3,4]` → `[1,3,6,4]` → `[1,3,6,10]`.

**Complexity:** Time **O(n)**, Space **O(1)** extra.

**Interview note:** modifying the input is fine here (LeetCode returns it). In real code or if asked, allocate a new array to avoid side effects, and say so: interviewers like hearing you consider it.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class RunningSum {

    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) nums[i] += nums[i - 1];
        return nums;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [1,2,3,4]
2. example 2: [3,1,2,10,1]
3. all ones [1,1,1,1,1]
4. edge: single [-7]
5. negatives [5,-5,5,-5]

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-find-the-highest-altitude/README.md)
