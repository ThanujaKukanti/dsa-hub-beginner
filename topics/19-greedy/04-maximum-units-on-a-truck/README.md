# Maximum Units on a Truck

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1710 Maximum Units on a Truck](https://leetcode.com/problems/maximum-units-on-a-truck/) &nbsp;·&nbsp; **Topic:** Greedy

[← Previous](../03-can-place-flowers/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

You put boxes on a truck. `boxTypes[i] = [numberOfBoxes_i, unitsPerBox_i]`. The truck can carry at most `truckSize` **boxes**. Return the maximum total number of **units** you can load.

**Example 1**
```
Input:  boxTypes = [[1,3],[2,2],[3,1]], truckSize = 4
Output: 8          (1 box × 3 + 2 boxes × 2 + 1 box × 1)
```

**Example 2**
```
Input:  boxTypes = [[5,10],[2,5],[4,7],[3,9]], truckSize = 10
Output: 91         (5×10 + 3×9 + 2×7)
```

**Constraints:** `1 <= boxTypes.length <= 1000`, `1 <= numberOfBoxes, unitsPerBox <= 1000`, `1 <= truckSize <= 10^6`

## Your task

1. Open [`MaximumUnitsOnTruck.java`](MaximumUnitsOnTruck.java) and write your code where it says `TODO`.
2. Run it from this folder: `java MaximumUnitsOnTruck.java` (or `./judge.sh MaximumUnitsOnTruck` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Every box takes exactly one slot. So which boxes should go first?

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Sort by units per box, descending. Take as many as fit from each type in that order.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Greedy: best value per unit first.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Why greedy works here:** every box costs the same (one slot), so a box with more units is always at least as good as one with fewer. Swapping a worse box for a better one never hurts (exchange argument).

**Algorithm**
```
sort boxTypes by units descending
total = 0
for [count, units] in boxTypes:
    take = min(count, truckSize)
    total += take * units
    truckSize -= take
    if truckSize == 0: break
return total
```

**Dry run (example 2):** sorted by units: [5,10], [3,9], [4,7], [2,5] → take 5 (50), 3 (27), 2 of the 7s (14) → **91**.

**Complexity:** Time **O(n log n)**; with units ≤ 1000, counting sort by units makes it O(n + 1000). Space O(1) extra.

**Contrast:** if boxes had different **sizes**, this would become a knapsack problem, and greedy by ratio would no longer be guaranteed optimal for indivisible items.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class MaximumUnitsOnTruck {

    public int maximumUnits(int[][] boxTypes, int truckSize) {
        int[][] boxes = boxTypes.clone();
        Arrays.sort(boxes, (a, b) -> Integer.compare(b[1], a[1]));
        int total = 0;
        for (int[] bt : boxes) {
            int take = Math.min(bt[0], truckSize);
            total += take * bt[1];
            truckSize -= take;
            if (truckSize == 0) break;
        }
        return total;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 5 tests check</b></summary>

1. example 1
2. example 2
3. truck bigger than all boxes
4. truck size 1 takes the best box
5. max values

</details>

---

[← Previous](../03-can-place-flowers/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
