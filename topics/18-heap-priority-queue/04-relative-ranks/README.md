# Relative Ranks

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#506 Relative Ranks](https://leetcode.com/problems/relative-ranks/) &nbsp;·&nbsp; **Topic:** Heap / Priority Queue

[← Previous](../03-the-k-weakest-rows-in-a-matrix/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

You're given `score`, where `score[i]` is the score of athlete `i`. All scores are **unique**. Athletes are ranked by score (highest = 1st). Return `answer` where `answer[i]` is athlete `i`'s rank:
- 1st place → `"Gold Medal"`, 2nd → `"Silver Medal"`, 3rd → `"Bronze Medal"`,
- 4th place and below → the placement number as a string (`"4"`, `"5"`, …).

**Example 1**
```
Input:  score = [5,4,3,2,1]
Output: ["Gold Medal","Silver Medal","Bronze Medal","4","5"]
```

**Example 2**
```
Input:  score = [10,3,8,9,4]
Output: ["Gold Medal","5","Bronze Medal","Silver Medal","4"]
```

**Constraints:** `1 <= n <= 10^4`, `0 <= score[i] <= 10^6`, all unique.

## Your task

1. Open [`RelativeRanks.java`](RelativeRanks.java) and write your code where it says `TODO`.
2. Run it from this folder: `java RelativeRanks.java` (or `./judge.sh RelativeRanks` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

You need to process athletes from highest score to lowest, but write each answer at the athlete's **original** index.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

A max-heap of indices ordered by score, or sort the indices by score descending.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Heap ordered by a key, remembering original indices.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach: max-heap of indices**
```
pq = max-heap of indices, comparing score[i]
add all indices
for place = 1..n:
    i = pq.poll()
    answer[i] = place == 1 ? "Gold Medal" : place == 2 ? "Silver Medal" : place == 3 ? "Bronze Medal" : String.valueOf(place)
```

**Equivalent:** sort an `Integer[]` of indices by score descending (same O(n log n)).

**Dry run** `[10,3,8,9,4]`: order by score: 10 (i0), 9 (i3), 8 (i2), 4 (i4), 3 (i1) → i0 Gold, i3 Silver, i2 Bronze, i4 "4", i1 "5".

**Complexity:** Time **O(n log n)**, Space **O(n)**.

**Counting alternative:** scores ≤ 10⁶, so an array `pos[score] = index + 1` then a scan from high to low gives O(n + maxScore). Worth mentioning when values are bounded.

**Key skill:** sorting or heaping **indices** (not values), so you can write results back to the original positions. You'll use it constantly.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class RelativeRanks {

    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(score[b], score[a]));
        for (int i = 0; i < n; i++) pq.offer(i);
        String[] ans = new String[n];
        for (int place = 1; place <= n; place++) {
            int i = pq.poll();
            if (place == 1) ans[i] = "Gold Medal";
            else if (place == 2) ans[i] = "Silver Medal";
            else if (place == 3) ans[i] = "Bronze Medal";
            else ans[i] = String.valueOf(place);
        }
        return ans;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: [5,4,3,2,1]
2. example 2: [10,3,8,9,4]
3. single athlete
4. two athletes, ascending
5. ranks 10 and beyond

</details>

---

[← Previous](../03-the-k-weakest-rows-in-a-matrix/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
