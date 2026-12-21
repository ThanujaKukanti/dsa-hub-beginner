# Number of 1 Bits

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#191 Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) &nbsp;·&nbsp; **Topic:** Bit Manipulation

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-power-of-two/README.md)

## Problem

Given a positive integer `n`, return the number of **set bits** (1s) in its binary representation (also called the Hamming weight).

**Example 1**
```
Input:  n = 11       (binary 1011)
Output: 3
```

**Example 2**
```
Input:  n = 128      (binary 10000000)
Output: 1
```

**Example 3**
```
Input:  n = 2147483645   (binary 1111111111111111111111111111101)
Output: 30
```

**Constraints:** `1 <= n <= 2^31 - 1`

**Follow-up:** if this function is called many times, how would you optimise it?

## Your task

1. Open [`NumberOf1Bits.java`](NumberOf1Bits.java) and write your code where it says `TODO`.
2. Run it from this folder: `java NumberOf1Bits.java` (or `./judge.sh NumberOf1Bits` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Check the lowest bit with `n & 1`, then shift right. Repeat 32 times.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Faster: `n & (n - 1)` removes the lowest set bit. Count how many times you can do that before n becomes 0.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Count / strip set bits** (Brian Kernighan's trick).

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Approach 1: check every bit**
```
count = 0
for i in 0..31: count += (n >>> i) & 1
```
Always 32 iterations, O(1).

**Approach 2: Kernighan (loops only once per 1-bit)**
```
count = 0
while n != 0: n &= n - 1; count++
```

**Dry run** `n = 11 (1011)`: 1011 → 1010 → 1000 → 0000 → **3** iterations.

**Complexity:** Time **O(number of set bits)** ≤ 32 → O(1); Space **O(1)**.

**Follow-up (called many times):** precompute a lookup table of popcounts for all 256 byte values (or 65536 16-bit values), then the answer is the sum over the 4 bytes: 4 lookups per call. This is how fast popcount worked before CPUs had a dedicated instruction (`Integer.bitCount` uses it today).

**Pitfall:** for negative inputs (LeetCode's older version treated n as unsigned), use `>>>`, not `>>`, or the loop never ends with approach 1 written as `while (n != 0) n >>= 1`.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class NumberOf1Bits {

    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= n - 1;
            count++;
        }
        return count;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 7 tests check</b></summary>

1. example 1: 11 (1011)
2. example 2: 128
3. example 3: 2147483645
4. edge: 1
5. all ones: 2^31-1
6. alternating 0x55555555
7. negative input -1 (unsigned 0xFFFFFFFF)

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-power-of-two/README.md)
