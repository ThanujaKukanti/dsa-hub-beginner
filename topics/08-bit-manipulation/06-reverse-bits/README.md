# Reverse Bits

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#190 Reverse Bits](https://leetcode.com/problems/reverse-bits/) &nbsp;·&nbsp; **Topic:** Bit Manipulation

[← Previous](../05-counting-bits/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)

## Problem

Reverse the bits of a given **32-bit** integer: bit 0 becomes bit 31, bit 1 becomes bit 30, and so on.

In Java there is no unsigned int, so inputs and outputs above 2³¹ − 1 appear as negative numbers. Treat them as raw 32-bit patterns.

**Example 1**
```
Input:  n = 43261596   (00000010100101000001111010011100)
Output:     964176192  (00111001011110000010100101000000)
```

**Example 2**
```
Input:  n = 1          (000...0001)
Output: -2147483648    (1000...000)
```

**Constraints:** the input is a 32-bit integer.

**Follow-up:** if this function is called many times, how would you optimise it?

## Your task

1. Open [`ReverseBits.java`](ReverseBits.java) and write your code where it says `TODO`.
2. Run it from this folder: `java ReverseBits.java` (or `./judge.sh ReverseBits` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

Process 32 times: take the lowest bit of `n`, append it to the result from the right, then shift `n` right.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

`res = (res << 1) | (n & 1); n >>>= 1;`, using `>>>` so negative numbers shift in zeros.

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Build a result bit by bit.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Algorithm**
```
res = 0
repeat 32 times:
    res = (res << 1) | (n & 1)    // make room, add n's lowest bit
    n >>>= 1                      // next bit of n
return res
```
The first bit read (n's bit 0) gets shifted left 31 more times and ends up at bit 31.

**Dry run (4-bit version):** n = 0011 → res 0001 → 0011 → 0110 → 1100 ✓ (reversed).

**Complexity:** Time **O(32) = O(1)**, Space **O(1)**.

**Follow-up (many calls):**
- Cache the reverse of each **byte** (256 entries). Reverse the 4 bytes via the table and also reverse the byte order.
- Or the divide-and-conquer swap: swap 16-bit halves, then 8-bit groups, then 4, 2, 1 using masks (`0xFF00FF00`, `0xF0F0F0F0`…). That's what `Integer.reverse` does.

**Pitfalls:** `n >> 1` on a negative n drags in 1s (still terminates here because we loop exactly 32 times, but `>>>` is the right habit). Don't stop early when n becomes 0: the remaining shifts of `res` matter.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class ReverseBits {

    public int reverseBits(int n) {
        int res = 0;
        for (int i = 0; i < 32; i++) {
            res = (res << 1) | (n & 1);
            n >>>= 1;
        }
        return res;
    }
}
```

</details>

<details>
<summary><b>🧪 What the 6 tests check</b></summary>

1. example 1: 43261596
2. example 2: 1 -> 2^31 (as int)
3. 0 -> 0
4. -1 (all ones) -> -1
5. negative input -3 (11111111111111111111111111111101)
6. 2 -> 2^30

</details>

---

[← Previous](../05-counting-bits/README.md) · [Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md)
