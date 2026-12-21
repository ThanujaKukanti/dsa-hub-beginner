# Number of Students Unable to Eat Lunch

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1700 Number of Students Unable to Eat Lunch](https://leetcode.com/problems/number-of-students-unable-to-eat-lunch/) &nbsp;·&nbsp; **Topic:** Queue & Deque

[← Previous](../03-time-needed-to-buy-tickets/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

A cafeteria serves circular (`0`) and square (`1`) sandwiches. Students stand in a **queue**; sandwiches are in a **stack** (`sandwiches[0]` is on top). Each step:
- if the student at the front prefers the top sandwich, they take it and leave the queue,
- otherwise they go to the **back** of the queue.

This continues until no student in the queue wants the top sandwich. Return the number of students who can't eat.

**Example 1**
```
Input:  students = [1,1,0,0], sandwiches = [0,1,0,1]
Output: 0
```

**Example 2**
```
Input:  students = [1,1,1,0,0,1], sandwiches = [1,0,0,0,1,1]
Output: 3
```

**Constraints:** `1 <= n <= 100`, `students.length == sandwiches.length`, values are 0 or 1.

## Your task

1. Open [`StudentsUnableToEatLunch.java`](StudentsUnableToEatLunch.java) and write your code where it says `TODO`.
2. Run it from this folder: `java StudentsUnableToEatLunch.java` (or `./judge.sh StudentsUnableToEatLunch` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Students keep rotating, so their **order doesn't matter**, only how many want each type.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Count students wanting 0 and wanting 1. Go through the sandwiches in order: if someone wants the top one, decrement that count; otherwise stop. The remaining students can't eat.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Queue simulation → counting** (when rotation makes order irrelevant).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Simulation:** a queue of students; rotate until a full cycle passes with no one eating. Correct, O(n²) worst case.

**Key insight:** since unmatched students go to the back, the queue keeps cycling. If **any** student wants the top sandwich, they eventually reach the front and take it. So only the counts matter.

**Counting (O(n))**
```
count[0], count[1] = number of students preferring each
for s in sandwiches:
    if count[s] == 0: break      // nobody wants the top sandwich → stuck forever
    count[s]--
return count[0] + count[1]
```

**Dry run (example 2):** count1 = 4, count0 = 2. Sandwiches 1 (c1→3), 0 (c0→1), 0 (c0→0), 0 → nobody wants it → stop → 3 + 0 = **3**.

**Complexity:** Time **O(n)**, Space **O(1)**.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class StudentsUnableToEatLunch {

    public int countStudents(int[] students, int[] sandwiches) {
        int[] count = new int[2];
        for (int s : students) count[s]++;
        for (int sw : sandwiches) {
            if (count[sw] == 0) break;
            count[sw]--;
        }
        return count[0] + count[1];
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: everyone eats
2. example 2: 3 can't eat
3. nobody wants the first sandwich
4. edge: one student, match
5. stuck on the last sandwich

</details>

---

[← Previous](../03-time-needed-to-buy-tickets/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
