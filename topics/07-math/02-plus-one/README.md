# Plus One

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#66 Plus One](https://leetcode.com/problems/plus-one/) &nbsp;·&nbsp; **Topic:** Math & Number Tricks

[← Previous](../01-palindrome-number/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-happy-number/README.md)

## Problem

A large integer is given as an array `digits`, most significant digit first, with no leading zeros. Add one to it and return the resulting array of digits.

**Example 1**
```
Input:  digits = [1,2,3]
Output: [1,2,4]
```

**Example 2**
```
Input:  digits = [4,3,2,1]
Output: [4,3,2,2]
```

**Example 3**
```
Input:  digits = [9]
Output: [1,0]
```

**Constraints:** `1 <= digits.length <= 100`, `0 <= digits[i] <= 9`

## Your task

1. Open [`PlusOne.java`](PlusOne.java) and write your code where it says `TODO`.
2. Run it from this folder: `java PlusOne.java` (or `./judge.sh PlusOne` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

You can't convert it to an int or long: 100 digits is far too big. Do it like on paper, from the last digit.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

A digit less than 9: add 1 and you're done. A 9: it becomes 0 and the carry moves left. If every digit was 9, you need a new array.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Carry propagation from the right.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
for i from n-1 down to 0:
    if digits[i] < 9:
        digits[i]++
        return digits            // no more carry
    digits[i] = 0                // 9 + 1 = 10 → write 0, carry 1
// all digits were 9
result = new int[n+1]; result[0] = 1   // rest are already 0
return result
```

**Dry run**
- `[1,2,9]` → 9→0 carry → 2→3 → return `[1,3,0]`
- `[9,9]` → 0, 0 → loop ends → `[1,0,0]`

**Complexity:** Time **O(n)** worst case (all 9s), O(1) typically. Space **O(1)**, or O(n) only in the all-9s case.

**Pitfall:** `Long.parseLong` / converting to a number overflows for 20+ digits. The test with 100 digits checks that.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class PlusOne {

    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: [1,2,3]
2. example 2: [4,3,2,1]
3. example 3: [9]
4. carry in middle [1,9,9]
5. all nines [9,9,9]
6. edge: [0]
7. 100 nines (too big for long)

</details>

---

[← Previous](../01-palindrome-number/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-happy-number/README.md)
