# Can Place Flowers

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#605 Can Place Flowers](https://leetcode.com/problems/can-place-flowers/) &nbsp;·&nbsp; **Topic:** Greedy

[← Previous](../02-lemonade-change/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-maximum-units-on-a-truck/README.md)

## Problem

A flowerbed is an array of `0` (empty) and `1` (planted). Flowers can't be planted in **adjacent** plots. Given the `flowerbed` (which already follows the rule) and an integer `n`, return `true` if `n` new flowers can be planted without breaking the rule.

**Example 1**
```
Input:  flowerbed = [1,0,0,0,1], n = 1
Output: true       (plant at index 2)
```

**Example 2**
```
Input:  flowerbed = [1,0,0,0,1], n = 2
Output: false
```

**Constraints:** `1 <= flowerbed.length <= 2 * 10^4`, `0 <= n <= flowerbed.length`

## Your task

1. Open [`CanPlaceFlowers.java`](CanPlaceFlowers.java) and write your code where it says `TODO`.
2. Run it from this folder: `java CanPlaceFlowers.java` (or `./judge.sh CanPlaceFlowers` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Scan left to right. When can you plant at index `i`? Treat positions outside the array as empty.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Plant as soon as `flowerbed[i-1]`, `flowerbed[i]` and `flowerbed[i+1]` are all empty. Planting early never hurts.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Greedy: scan and decide** (plant at the earliest valid spot).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
count = 0
for i in 0..len-1:
    leftEmpty  = i == 0       or bed[i-1] == 0
    rightEmpty = i == len - 1 or bed[i+1] == 0
    if bed[i] == 0 and leftEmpty and rightEmpty:
        bed[i] = 1; count++
        if count >= n: return true
return count >= n
```

**Why planting early is safe:** if an optimal arrangement leaves spot i empty while it was plantable, the first flower it places in this empty stretch can be moved left to i without conflicts (everything to its left is empty). So greedy plants at least as many.

**Dry run** `[1,0,0,0,1]`: i=1 (left is 1) no, i=2 (0,0,0) plant → 1, i=3 (left now 1) no → count 1.

**Complexity:** Time **O(len)**, Space **O(1)**. It modifies the input; use a "last planted" variable if you mustn't.

**Edge cases:** single plot `[0]` with n=1 → true; n = 0 → always true.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class CanPlaceFlowers {

    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int count = 0, len = flowerbed.length;
        for (int i = 0; i < len && count < n; i++) {
            boolean leftEmpty = i == 0 || flowerbed[i - 1] == 0;
            boolean rightEmpty = i == len - 1 || flowerbed[i + 1] == 0;
            if (flowerbed[i] == 0 && leftEmpty && rightEmpty) {
                flowerbed[i] = 1;
                count++;
            }
        }
        return count >= n;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: n=1
2. example 2: n=2
3. single empty plot
4. n = 0 always true
5. edges count as empty: [0,0,1,0,0], n=2
6. all empty, 5 plots, n=3
7. all empty, 5 plots, n=4

</details>

---

[← Previous](../02-lemonade-change/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../04-maximum-units-on-a-truck/README.md)
