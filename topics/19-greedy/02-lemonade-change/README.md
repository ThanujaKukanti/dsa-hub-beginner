# Lemonade Change

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#860 Lemonade Change](https://leetcode.com/problems/lemonade-change/) &nbsp;·&nbsp; **Topic:** Greedy

[← Previous](../01-assign-cookies/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-can-place-flowers/README.md)

## Problem

Lemonade costs **$5**. Customers queue and each pays with one bill: `$5`, `$10` or `$20` (`bills[i]`). You start with **no change**. You must give each customer correct change. Return `true` if you can give everyone correct change.

**Example 1**
```
Input:  bills = [5,5,5,10,20]
Output: true
```

**Example 2**
```
Input:  bills = [5,5,10,10,20]
Output: false
5, 5 → keep two $5. 10 → give a $5 back. 10 → give the last $5. 20 → need $15: you only have two $10s → fail.
```

**Constraints:** `1 <= bills.length <= 10^5`, `bills[i]` in {5, 10, 20}

## Your task

1. Open [`LemonadeChange.java`](LemonadeChange.java) and write your code where it says `TODO`.
2. Run it from this folder: `java LemonadeChange.java` (or `./judge.sh LemonadeChange` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

You only need to count how many $5 and $10 bills you hold ($20s are never useful as change).

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

For a $20 you can give back $10+$5 or $5+$5+$5. Which choice keeps you more flexible?

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Greedy: scan and decide with a small state** (prefer using the less flexible bill).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
five = ten = 0
for b in bills:
    if b == 5: five++
    elif b == 10: if five == 0: return false; five--; ten++
    else (20):
        if ten > 0 and five > 0: ten--; five--        // prefer 10 + 5
        elif five >= 3: five -= 3
        else: return false
return true
```

**Why prefer $10 + $5?** A $5 can make change for both $10 and $20, but a $10 only helps with $20s. Spend the less flexible bill first.

**Counterexample to the other order:** `[5,5,5,10,20,10]`: paying the 20 with 5+5+5 leaves {10, 10} and you can't change the last $10. Paying with 10+5 leaves {5, 5, 10} and works.

**Complexity:** Time **O(n)**, Space **O(1)**.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class LemonadeChange {

    public boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;
        for (int b : bills) {
            if (b == 5) {
                five++;
            } else if (b == 10) {
                if (five == 0) return false;
                five--;
                ten++;
            } else {
                if (ten > 0 && five > 0) {
                    ten--;
                    five--;
                } else if (five >= 3) {
                    five -= 3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: [5,5,5,10,20]
2. example 2: [5,5,10,10,20]
3. first customer pays 10
4. prefer 10+5 for a 20
5. three fives for a 20
6. all fives

</details>

---

[← Previous](../01-assign-cookies/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-can-place-flowers/README.md)
