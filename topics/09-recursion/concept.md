# 09 · Recursion — Concept

A recursive function **solves a problem by calling itself on a smaller version of the same problem**. It's the foundation of trees, backtracking, divide and conquer, and dynamic programming.

---

## The two parts every recursive function needs

```java
int factorial(int n) {
    if (n <= 1) return 1;            // 1) BASE CASE: small enough to answer directly
    return n * factorial(n - 1);     // 2) RECURSIVE CASE: shrink the problem, trust the call
}
```
Forget the base case (or never reach it) and you get a `StackOverflowError`.

## What actually happens: the call stack

Each call gets its own **stack frame** (its own `n`). Frames pile up until the base case, then **unwind**, returning values back up.

```
factorial(4)
│ 4 * factorial(3)
│     │ 3 * factorial(2)
│     │     │ 2 * factorial(1)
│     │     │     └─ returns 1          ← base case
│     │     └─ returns 2 * 1 = 2
│     └─ returns 3 * 2 = 6
└─ returns 4 * 6 = 24
```
- **Space:** O(depth) for the frames. Depth 10⁵ can overflow Java's default stack (~10⁴ frames is usually safe).
- Anything recursive can be written with a loop and an explicit stack, and vice versa.

## The "leap of faith"

Don't trace every call in your head. Instead:
1. Assume `f(smaller)` already works.
2. Show how to build `f(n)` from it.
3. Make sure the base case is correct.

That's mathematical induction, and it's how you'll reason about trees.

## Recursion trees and complexity

**Complexity = number of calls × work per call.**

```
fib(5) without memo: every call branches into two
                         fib(5)
                  ┌────────┴────────┐
               fib(4)             fib(3)
            ┌────┴────┐         ┌───┴───┐
         fib(3)    fib(2)    fib(2)   fib(1)
        ┌──┴──┐     ...       ...
     fib(2) fib(1)
```
- ~2ⁿ calls → **O(2ⁿ)** time, O(n) depth.
- `fib(3)` is computed twice, `fib(2)` three times… That's **overlapping subproblems**.

## Memoisation: remember answers

```java
Map<Integer, Integer> memo = new HashMap<>();    // or an int[] array
int fib(int n) {
    if (n <= 1) return n;
    if (memo.containsKey(n)) return memo.get(n);
    int r = fib(n - 1) + fib(n - 2);
    memo.put(n, r);
    return r;
}
```
Now each `n` is computed once → **O(n)** time. Memoised recursion = **top-down dynamic programming** (topic 25).

## Kinds of recursion you'll meet

| Kind | Shape | Example |
|---|---|---|
| linear | one call per level | factorial, power of three, reverse a list |
| binary / tree | two calls per level | fibonacci, tree traversal, merge sort |
| divide & conquer | split in halves, combine | merge sort, quick sort, binary search |
| backtracking | try a choice, recurse, undo | subsets, permutations (topic 21) |
| mutual | f calls g, g calls f | parsers, even/odd |

## Basic implementation: classic recursive functions

```java
int sumDigits(int n) { return n < 10 ? n : n % 10 + sumDigits(n / 10); }

long power(long x, int n) {                 // fast power: O(log n)
    if (n == 0) return 1;
    long half = power(x, n / 2);
    return (n % 2 == 0) ? half * half : half * half * x;
}

boolean isPalindrome(String s, int l, int r) {
    if (l >= r) return true;
    return s.charAt(l) == s.charAt(r) && isPalindrome(s, l + 1, r - 1);
}

void printBinary(int n) {                   // prints n in binary
    if (n > 1) printBinary(n / 2);
    System.out.print(n % 2);
}
```

---

Next: [patterns.md](patterns.md)
