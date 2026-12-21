# Find the Town Judge

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#997 Find the Town Judge](https://leetcode.com/problems/find-the-town-judge/) &nbsp;·&nbsp; **Topic:** Graphs (BFS / DFS)

[← Previous](../01-find-center-of-star-graph/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-flood-fill/README.md)

## Problem

In a town of `n` people labelled `1..n`, one person may secretly be the **town judge**. If so:
1. the judge trusts nobody,
2. everybody else trusts the judge,
3. exactly one person satisfies 1 and 2.

`trust[i] = [a, b]` means person `a` trusts person `b`. Return the judge's label, or `-1` if there isn't one.

**Example 1**
```
Input:  n = 2, trust = [[1,2]]
Output: 2
```

**Example 2**
```
Input:  n = 3, trust = [[1,3],[2,3]]
Output: 3
```

**Example 3**
```
Input:  n = 3, trust = [[1,3],[2,3],[3,1]]
Output: -1         (3 trusts 1, so 3 can't be the judge)
```

**Constraints:** `1 <= n <= 1000`, `0 <= trust.length <= 10^4`, all pairs unique, `a != b`.

## Your task

1. Open [`FindTheTownJudge.java`](FindTheTownJudge.java) and write your code where it says `TODO`.
2. Run it from this folder: `java FindTheTownJudge.java` (or `./judge.sh FindTheTownJudge` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Think of trust as a directed graph. What are the judge's in-degree and out-degree?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

In-degree n − 1, out-degree 0. One array is enough: `score[b]++` for being trusted, `score[a]--` for trusting. The judge has score n − 1.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Degree counting** on a directed graph (in-degree − out-degree).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Graph view:** an edge `a → b` for "a trusts b". The judge has:
- out-degree **0** (trusts nobody),
- in-degree **n − 1** (trusted by everyone else).

**One array**
```
score[1..n] = 0
for [a, b] in trust: score[a]--; score[b]++
for p in 1..n: if score[p] == n - 1: return p
return -1
```
Why does `score == n − 1` imply both conditions? The maximum in-degree is n − 1; any outgoing trust would subtract 1. So score n − 1 is only reachable with in = n − 1 **and** out = 0.

**Dry run (example 3):** score[1] = −1 + 1 = 0, score[2] = −1, score[3] = 2 − 1 = 1 → nobody has 2 → **−1**.

**Complexity:** Time **O(n + T)**, Space **O(n)**.

**Edge case:** n = 1 with no trust → person 1 is the judge (score 0 = n − 1). A test checks it.

**Related (Level 2):** *Find the Celebrity* (Premium) is the same idea with an API: O(n) with an elimination trick.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class FindTheTownJudge {

    public int findJudge(int n, int[][] trust) {
        int[] score = new int[n + 1];
        for (int[] t : trust) {
            score[t[0]]--;
            score[t[1]]++;
        }
        for (int p = 1; p <= n; p++) {
            if (score[p] == n - 1) return p;
        }
        return -1;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: n=2
2. example 2: n=3
3. example 3: judge trusts someone
4. edge: n=1, no trust
5. n=2, no trust -> no judge
6. someone trusted by all but one
7. n=4 valid judge 3

</details>

---

[← Previous](../01-find-center-of-star-graph/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-flood-fill/README.md)
