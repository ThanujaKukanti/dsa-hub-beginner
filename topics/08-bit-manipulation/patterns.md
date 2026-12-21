# 08 · Bit Manipulation — Patterns & Cheat Sheet

**Signals:** "binary", "bits", "every element appears twice except…", "without extra space", "power of two", "XOR", "subsets of a small set".

---

## Pattern 1 · XOR cancels pairs

```
[4, 1, 2, 1, 2]  →  4 ^ 1 ^ 2 ^ 1 ^ 2 = 4
```
Problems: *Single Number*.

## Pattern 2 · XOR indices with values (find the missing one)

XOR all indices `0..n` with all values. Every present number cancels with its index, and the missing one remains.
```
nums = [3, 0, 1]   n = 3
(0^1^2^3) ^ (3^0^1) = 2
```
Same result with math: `n(n+1)/2 − sum(nums)`.
Problems: *Missing Number*.

## Pattern 3 · Count / strip set bits

```java
while (x != 0) { x &= x - 1; count++; }       // Brian Kernighan: one loop per 1-bit
```
Problems: *Number of 1 Bits*.

## Pattern 4 · Power of two ⇔ exactly one set bit

```
8  = 1000      8 & 7 = 1000 & 0111 = 0     ✓ power of two
12 = 1100     12 & 11 = 1100 & 1011 = 1000 ✗
```
`n > 0 && (n & (n - 1)) == 0`. (Don't forget `n > 0`: 0 and negatives aren't powers of two.)
Problems: *Power of Two*.

## Pattern 5 · DP on bits (reuse smaller answers)

`bits(i) = bits(i >> 1) + (i & 1)`: i has the same bits as i/2, plus its last bit.
```
i:      0 1 2 3 4 5 6 7
bits:   0 1 1 2 1 2 2 3
```
Problems: *Counting Bits*.

## Pattern 6 · Build a result bit by bit

Read the input's lowest bit, push it into the result from the other side:
```java
for (int i = 0; i < 32; i++) { res = (res << 1) | (n & 1); n >>>= 1; }
```
Problems: *Reverse Bits*. Use `>>>` so negative inputs don't bring in 1s.

## Coming in Level 2 / 3

- Single Number II (each other number ×3: count bits mod 3) and III (two singles: split by a differing bit)
- Sum of Two Integers without `+` (XOR + carry)
- Subsets via bitmasks; bitmask DP (TSP, shortest path visiting all nodes)
- Maximum XOR of Two Numbers (binary trie)
- Gray code, UTF-8 validation

## Cheat sheet

| Goal | Expression |
|---|---|
| is bit i set | `((x >> i) & 1) == 1` |
| set / clear / toggle bit i | `x \| (1<<i)` / `x & ~(1<<i)` / `x ^ (1<<i)` |
| remove lowest set bit | `x & (x - 1)` |
| lowest set bit only | `x & -x` |
| power of two | `x > 0 && (x & (x-1)) == 0` |
| is odd | `(x & 1) == 1` |
| multiply / divide by 2^k | `x << k` / `x >> k` |
| unsigned right shift | `x >>> k` |
| all subsets of n items | `for (int m = 0; m < (1 << n); m++)` |

**Common bugs:** operator precedence: `x & 1 == 0` means `x & (1 == 0)`, so always parenthesise `(x & 1) == 0` · using `>>` on negatives when you meant `>>>` · `1 << 31` is negative in Java · use `1L << k` for k ≥ 31.
