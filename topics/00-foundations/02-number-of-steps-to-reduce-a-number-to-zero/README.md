# Number of Steps to Reduce a Number to Zero

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1342 Number of Steps to Reduce a Number to Zero](https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/) &nbsp;·&nbsp; **Topic:** Foundations: Big-O and the Java Toolkit

[← Previous](../01-fizz-buzz/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-richest-customer-wealth/README.md)

## Problem

Given an integer `num`, return the number of steps to reduce it to zero.
In one step: if the number is **even**, divide it by 2; otherwise, subtract 1.

**Example 1**
```
Input:  num = 14
Output: 6
Explanation: 14 → 7 → 6 → 3 → 2 → 1 → 0
```

**Example 2**
```
Input:  num = 8
Output: 4      (8 → 4 → 2 → 1 → 0)
```

**Constraints:** `0 <= num <= 10^6`

## Your task

1. Open [`StepsToZero.java`](StepsToZero.java) and write your code where it says `TODO`.
2. Run it from this folder: `java StepsToZero.java` (or `./judge.sh StepsToZero` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Simulate it. How many times can a number be halved before reaching 0? That bounds the loop.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Bonus (bit view): dividing by 2 drops the last binary digit; subtracting 1 from an odd number turns its last 1-bit into 0.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Simulation** with a loop whose length is **O(log n)**, because the number at least halves every two steps. Also a first look at **bit manipulation**.

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Simulation**

```
while num > 0:
    if num is even: num /= 2  else: num -= 1
    steps++
```
An odd number becomes even after one step, and then it halves. So the number at least halves every 2 steps, and the loop runs at most about 2·log₂(num) times.

**Complexity:** Time **O(log n)**, Space **O(1)**.

**The bit-trick view (nice to mention)**

In binary, "divide by 2" removes the last bit and "subtract 1" from an odd number clears its last bit. So:
- every **1-bit** costs one subtract step,
- every bit except the leading one costs one halving step.

`steps = (number of 1-bits) + (number of bits − 1)`. For 14 = `1110₂`: 3 ones + (4 − 1) = 6 ✓.

```java
return num == 0 ? 0 : Integer.bitCount(num) + (31 - Integer.numberOfLeadingZeros(num));
```

**Edge cases:** `num = 0` → 0 steps.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class StepsToZero {

    public int numberOfSteps(int num) {
        int steps = 0;
        while (num > 0) {
            if (num % 2 == 0) num /= 2;
            else num -= 1;
            steps++;
        }
        return steps;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: num=14
2. example 2: num=8
3. num=123
4. edge: num=0
5. edge: num=1
6. max: num=1000000

</details>

---

[← Previous](../01-fizz-buzz/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../03-richest-customer-wealth/README.md)
