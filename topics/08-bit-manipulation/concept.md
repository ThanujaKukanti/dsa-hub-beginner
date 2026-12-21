# 08 · Bit Manipulation — Concept

Computers store integers in **binary**. Bit tricks operate on all 32 bits at once in O(1), and some problems become one-liners.

---

## 1. Binary and two's complement

```
13 in 8 bits:   0000 1101          = 8 + 4 + 1
bit positions:  7654 3210          bit i is worth 2^i

-13 (two's complement) = invert all bits of 13, then add 1:
                1111 0010 + 1 = 1111 0011
```
- Java `int` = 32 bits, **signed**. The leftmost bit is the sign bit.
- `Integer.MIN_VALUE` = `1000…0000`, `-1` = `1111…1111`.

## 2. The operators

| Op | Name | Example (5 = 0101, 3 = 0011) | Meaning |
|---|---|---|---|
| `&` | AND | `5 & 3 = 0001 = 1` | 1 where both are 1 |
| `\|` | OR | `5 \| 3 = 0111 = 7` | 1 where either is 1 |
| `^` | XOR | `5 ^ 3 = 0110 = 6` | 1 where they **differ** |
| `~` | NOT | `~5 = …1010 = -6` | flip every bit |
| `<<` | left shift | `5 << 1 = 1010 = 10` | × 2 |
| `>>` | arithmetic right shift | `-8 >> 1 = -4` | ÷ 2, keeps the sign |
| `>>>` | logical right shift | `-8 >>> 28 = 15` | fills with 0 (unsigned view) |

## 3. Single-bit operations (memorise these)

```java
(x >> i) & 1          // read bit i (0 or 1)
x | (1 << i)          // set bit i
x & ~(1 << i)         // clear bit i
x ^ (1 << i)          // toggle bit i
x & (x - 1)           // clear the LOWEST set bit
x & -x                // keep ONLY the lowest set bit
```

Why `x & (x - 1)` works:
```
x       = 1011 0100
x - 1   = 1011 0011      (subtracting 1 flips the lowest 1 and every 0 below it)
x&(x-1) = 1011 0000      → the lowest 1 is gone
```

## 4. XOR superpowers

```
x ^ x = 0         x ^ 0 = x         XOR is commutative and associative
```
So XOR-ing a list where everything appears twice except one value leaves **only that value**:
```
4 ^ 1 ^ 2 ^ 1 ^ 2 = 4 ^ (1^1) ^ (2^2) = 4 ^ 0 ^ 0 = 4
```

## 5. Useful Java built-ins

```java
Integer.bitCount(x)               // number of 1 bits (popcount)
Integer.toBinaryString(x)         // "1101"
Integer.highestOneBit(x)          // 13 → 8
Integer.numberOfTrailingZeros(x)  // 12 (1100) → 2
Integer.reverse(x)                // reverse all 32 bits
Long.bitCount(...), etc.
```
In an interview, know how to write them by hand; mention the built-ins as the production choice.

## 6. Basic implementation: count bits by hand, two ways

```java
static int popcountLoop(int x) {         // looks at all 32 bits
    int c = 0;
    for (int i = 0; i < 32; i++) c += (x >>> i) & 1;
    return c;
}

static int popcountKernighan(int x) {    // loops once per SET bit
    int c = 0;
    while (x != 0) { x &= x - 1; c++; }
    return c;
}
```

## 7. Bitmasks represent sets

With n ≤ 20–30 items, an `int` can represent a **subset**: bit i = item i is chosen.
```
items  {a, b, c}       mask 101 = {a, c}
all subsets: for (int mask = 0; mask < (1 << n); mask++)
```
That's the base of bitmask DP (Level 3).

---

Next: [patterns.md](patterns.md)
