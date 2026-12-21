# 07 · Math — Patterns & Cheat Sheet

**Signals:** "digits", "integer", "palindrome number", "base / column title", "plus one", "happy", "without converting to string", "modulo 10⁹+7".

---

## Pattern 1 · Peel digits with `% 10` and `/ 10`

```java
int rev = 0;
while (x > 0) { rev = rev * 10 + x % 10; x /= 10; }
```
**Half-reversal trick** (Palindrome Number): reverse only until the reversed half ≥ the remaining half. No overflow possible, half the work.
```
x = 1221:  x=122 rev=1 → x=12 rev=12 → stop (rev >= x) → 12 == 12 ✓
x = 12321: x=1232 rev=1 → x=123 rev=12 → x=12 rev=123 → stop → x == rev/10 ✓ (middle digit ignored)
```

## Pattern 2 · Carry from the right

```
digits [1, 2, 9] + 1:   9+1=10 → write 0, carry 1 → 2+1=3, no carry → stop → [1, 3, 0]
```
Stop as soon as there's no carry. Only an all-9s number needs a new array.
Problems: *Plus One*. Level 2: *Add Two Numbers* (linked lists), *Add Binary*, *Multiply Strings*.

## Pattern 3 · Horner's rule for bases

```java
int value = 0;
for (char ch : s.toCharArray()) value = value * BASE + digitValue(ch);
```
Problems: *Excel Sheet Column Number* (base 26 with digits 1..26). Reverse direction (number → title) is Level 2.

## Pattern 4 · Detect a cycle in a number sequence

```java
int slow = n, fast = next(n);
while (fast != 1 && slow != fast) { slow = next(slow); fast = next(next(fast)); }
return fast == 1;
```
Problems: *Happy Number*. The same Floyd idea finds cycles in linked lists (topic 12) and duplicates in arrays (Level 2: *Find the Duplicate Number*).

## Pattern 5 · Guard against overflow

- Widen first: `(long) a * b`, `(long) a + b`.
- Or compare before multiplying: `if (x > (Integer.MAX_VALUE - d) / 10) overflow`.
- Or avoid the big value entirely (the half-reversal trick).

## Coming in Level 2 / 3

- Sieve of Eratosthenes (Count Primes), GCD/LCM problems
- Fast power `pow(x, n)` in O(log n)
- Reverse Integer with overflow checks, String to Integer (atoi)
- Excel column title (number → base-26 string without zero)
- Combinatorics: nCr with modular inverse, Pascal's triangle mod p (Level 3)
- Geometry: points on a line (slope as a reduced fraction), rectangle overlap

## Cheat sheet

| Task | Code |
|---|---|
| last digit / drop it | `n % 10` / `n / 10` |
| number of digits | `String.valueOf(n).length()` or loop |
| safe product | `(long) a * b` |
| positive modulo | `Math.floorMod(a, m)` |
| base-b parsing | `v = v * b + d` |
| integer square root | `(int) Math.sqrt(n)` (then adjust ±1 for big n) |
| is power of 10 / 2 … | loop divide, or bit tricks (topic 08) |

**Common bugs:** negative numbers with `%` · overflow when reversing · forgetting the all-9s case in Plus One · comparing `double`s with `==`.
