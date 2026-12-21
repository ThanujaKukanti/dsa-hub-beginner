# 07 · Math & Number Tricks — Concept

Interview math is not about formulas but about **handling numbers safely**: digits, overflow, bases, modulo and cycles.

---

## 1. Digits of a number

```
n = 4721
n % 10 = 1   → last digit          n / 10 = 472  → drop last digit
472 % 10 = 2                       472 / 10 = 47
...
```
```java
while (n > 0) {
    int d = n % 10;      // process digit d (right to left)
    n /= 10;
}
// build a number from digits (left to right): num = num * 10 + d
```
The loop runs once per digit: **O(log₁₀ n)**, at most 10 iterations for an int.

## 2. Overflow: the #1 source of wrong answers

```
int  : -2,147,483,648 … 2,147,483,647     (≈ ±2.1 × 10⁹)
long : ≈ ±9.2 × 10¹⁸
```
```java
int a = 2_000_000_000, b = 2_000_000_000;
int bad = a + b;            // -294,967,296  (wrapped around!)
long ok = (long) a + b;     // 4,000,000,000  (cast BEFORE the operation)
Math.addExact(a, b);        // throws ArithmeticException instead of silently wrapping
```
Reversing digits, multiplying, summing many values, `mid = (lo + hi) / 2`: all can overflow.

## 3. Bases (base 10, base 2, base 26 …)

A number in base `b` with digits `d₀ d₁ … dₖ` (left to right) is evaluated with **Horner's rule**:
```
value = 0
for each digit d: value = value * b + d

"ZY" in base 26 (A=1 … Z=26):  0*26 + 26 = 26  →  26*26 + 25 = 701
"1101" in base 2:  ((1*2+1)*2+0)*2+1 = 13
```
`Integer.toBinaryString(13)` → `"1101"`, `Integer.parseInt("1101", 2)` → 13.

## 4. Modulo arithmetic

```java
(a + b) % m == ((a % m) + (b % m)) % m
(a * b) % m == ((a % m) * (b % m)) % m      // use long for the product
Math.floorMod(-7, 3) == 2                     // Java's -7 % 3 is -1 (sign of the dividend)!
final int MOD = 1_000_000_007;               // "return the answer modulo 1e9+7"
```

## 5. Carry propagation (adding 1 to a big number stored as digits)

```
  9 9 9
+     1
-------
1 0 0 0        carry runs all the way left → the array grows by one
```

## 6. Cycle detection in a sequence of numbers

Repeatedly applying a function `f` (like "sum of squares of digits") must eventually **repeat** if the values stay bounded. Detect it with:
- a `HashSet` of seen values (O(k) space), or
- **Floyd's tortoise and hare**: slow = f(x), fast = f(f(x)). They meet inside the cycle (O(1) space).

```mermaid
flowchart LR
    A((19)) --> B((82)) --> C((68)) --> D((100)) --> E((1)) --> E
```

## 7. Basic implementation: GCD and checking primes

```java
static int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }   // Euclid, O(log min(a,b))
static long lcm(int a, int b) { return (long) a / gcd(a, b) * b; }

static boolean isPrime(int n) {                // trial division up to √n, O(√n)
    if (n < 2) return false;
    for (int d = 2; (long) d * d <= n; d++) if (n % d == 0) return false;
    return true;
}
```
(Level 2 adds the **Sieve of Eratosthenes** for all primes below n, and fast exponentiation.)

---

Next: [patterns.md](patterns.md)
