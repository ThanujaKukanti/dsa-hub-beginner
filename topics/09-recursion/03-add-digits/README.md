# Add Digits

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#258 Add Digits](https://leetcode.com/problems/add-digits/) &nbsp;·&nbsp; **Topic:** Recursion

[← Previous](../02-power-of-three/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Given an integer `num`, repeatedly add all its digits until the result has only one digit, and return it.

**Example 1**
```
Input:  num = 38
Output: 2          (3 + 8 = 11 → 1 + 1 = 2)
```

**Example 2**
```
Input:  num = 0
Output: 0
```

**Constraints:** `0 <= num <= 2^31 - 1`

**Follow-up:** O(1) runtime, without any loop or recursion?

## Your task

1. Open [`AddDigits.java`](AddDigits.java) and write your code where it says `TODO`.
2. Run it from this folder: `java AddDigits.java` (or `./judge.sh AddDigits` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Recursive: if num < 10, it's the answer; otherwise recurse on the sum of its digits.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

For the follow-up, write out the answers for 1..20. Do you see a repeating pattern of length 9?

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Recursion → loop → math shortcut** (the digital root).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Recursive / iterative**
```
addDigits(n) = n < 10 ? n : addDigits(digitSum(n))
```
The digit sum of an int is at most 9·10 = 90, so after one step the number is tiny: about O(log n) work in total.

**O(1) digital root**
A number and its digit sum leave the **same remainder mod 9** (because 10 ≡ 1 mod 9, so `d₁·10ᵏ + … ≡ d₁ + … + dₖ`). Repeating keeps the remainder, so the answer is n mod 9, except that multiples of 9 give 9 (not 0), and 0 gives 0:
```
num == 0 ? 0 : 1 + (num - 1) % 9
```
```
n:      1 2 3 4 5 6 7 8 9 10 11 ... 18 19
answer: 1 2 3 4 5 6 7 8 9  1  2 ...  9  1
```

**Complexity:** recursive **O(log n)** time and depth; formula **O(1)**.

**Interview tip:** give the simple recursion first, then show the formula with the mod-9 proof. Proving it is what impresses.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class AddDigits {

    public int addDigits(int num) {
        if (num < 10) return num;
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return addDigits(sum);
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: 38
2. example 2: 0
3. single digit 7
4. multiple of 9: 18
5. 10
6. Integer.MAX_VALUE
7. 999999999

</details>

---

[← Previous](../02-power-of-three/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
