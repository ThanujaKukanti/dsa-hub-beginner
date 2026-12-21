# Binary Watch

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#401 Binary Watch](https://leetcode.com/problems/binary-watch/) &nbsp;·&nbsp; **Topic:** Backtracking

[← Previous](../02-binary-tree-paths/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

A binary watch has 4 LEDs for the **hours** (0–11) and 6 LEDs for the **minutes** (0–59). Each LED is a bit (on = 1).

Given `turnedOn`, the number of LEDs currently on, return all possible times the watch could show, in any order (the tests sort them).
- Hours have no leading zero: `"1:00"`, not `"01:00"`.
- Minutes always have two digits: `"10:02"`, not `"10:2"`.

**Example 1**
```
Input:  turnedOn = 1
Output: ["0:01","0:02","0:04","0:08","0:16","0:32","1:00","2:00","4:00","8:00"]
```

**Example 2**
```
Input:  turnedOn = 9
Output: []
```

**Constraints:** `0 <= turnedOn <= 10`

## Your task

1. Open [`BinaryWatch.java`](BinaryWatch.java) and write your code where it says `TODO`.
2. Run it from this folder: `java BinaryWatch.java` (or `./judge.sh BinaryWatch` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Backtracking: choose which `turnedOn` of the 10 LEDs are on (combinations), and skip invalid hours/minutes.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Simpler: there are only 12 × 60 = 720 possible times. Try them all and keep those where `bitCount(h) + bitCount(m) == turnedOn`.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Choose k from a fixed set**: backtracking over combinations, or enumerate and filter.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: enumerate all times (simplest, recommended)**
```
for h in 0..11:
    for m in 0..59:
        if bitCount(h) + bitCount(m) == turnedOn:
            add h + ":" + (m < 10 ? "0" : "") + m
```
720 checks. Constant time, really.

**Approach 2: backtracking over the 10 LEDs**
Each LED has a value (hours 8,4,2,1; minutes 32,16,8,4,2,1). Choose `turnedOn` of them with a start index (combinations, no reordering); prune when hours > 11 or minutes > 59. It shows the backtracking pattern, but it's more code for the same result.

**When to prefer enumerating:** if the whole answer space is small (here 720), brute-forcing the **answers** and filtering is often simpler and less bug-prone than generating choices. Saying that out loud is a good interview signal.

**Complexity:** O(720) = **O(1)**.

**Edge cases:** `turnedOn = 0` → `["0:00"]`; `turnedOn ≥ 9` → none (max is 3 hour bits + 5 minute bits = 8, e.g. 11:59).

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class BinaryWatch {

    public List<String> readBinaryWatch(int turnedOn) {
        List<String> res = new ArrayList<>();
        for (int h = 0; h < 12; h++) {
            for (int m = 0; m < 60; m++) {
                if (Integer.bitCount(h) + Integer.bitCount(m) == turnedOn) {
                    res.add(h + ":" + (m < 10 ? "0" : "") + m);
                }
            }
        }
        return res;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1: turnedOn=1
2. example 2: turnedOn=9
3. turnedOn=0
4. turnedOn=8 (only 11:59 types)
5. turnedOn=2: count

</details>

---

[← Previous](../02-binary-tree-paths/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
