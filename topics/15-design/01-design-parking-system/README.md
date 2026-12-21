# Design Parking System

**Difficulty:** 🟢 Easy &nbsp;·&nbsp; **LeetCode:** [#1603 Design Parking System](https://leetcode.com/problems/design-parking-system/) &nbsp;·&nbsp; **Topic:** Design (Build a Data Structure)

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-design-hashset/README.md)

## Problem

Design a parking system for a lot with three kinds of spaces: big, medium and small, with a fixed number of slots for each size.

Implement `ParkingSystem`:
- `ParkingSystem(int big, int medium, int small)` sets the number of slots of each type.
- `boolean addCar(int carType)`: `carType` is 1 (big), 2 (medium) or 3 (small). A car can only park in a space of **its own** type. If one is free, park it and return `true`; otherwise return `false`.

**Example**
```
ParkingSystem ps = new ParkingSystem(1, 1, 0);
ps.addCar(1);   // true  (1 big slot)
ps.addCar(2);   // true
ps.addCar(3);   // false (no small slots)
ps.addCar(1);   // false (the big slot is taken)
```

**Constraints:** `0 <= big, medium, small <= 1000`, `carType` in {1, 2, 3}, at most 1000 calls.

*(In this file, `ParkingSystem` is a nested class. Paste only that class into LeetCode.)*

## Your task

1. Open [`DesignParkingSystem.java`](DesignParkingSystem.java) and write your code where it says `TODO`.
2. Run it from this folder: `java DesignParkingSystem.java` (or `./judge.sh DesignParkingSystem` from the repo root).
3. Every test runs, like LeetCode Submit. Aim for **ACCEPTED**, then submit on LeetCode with the link above.
4. Stuck for 20+ minutes? Open one hint at a time below. Open the explanation only after you've tried.

---

<details>
<summary><b>💡 Hint 1</b></summary>

You only need to know how many free slots of each type remain.

</details>

<details>
<summary><b>💡 Hint 2</b></summary>

Store them in an array indexed by `carType` (size 4, ignoring index 0).

</details>

<details>
<summary><b>🧩 Pattern</b></summary>

**Counters per category.**

</details>

<details>
<summary><b>📖 Explanation (brute force → optimal, dry run, complexity)</b></summary>

**Design**
- Field: `int[] slots = {0, big, medium, small}` (index = car type).
- `addCar(t)`: if `slots[t] > 0`, decrement and return true; else false.

**Complexity:** O(1) per call, O(1) space.

**Why an array beats three ifs:** no branching per type, and it extends to 100 types without code changes. Interviewers do notice that kind of thing.

**Follow-ups (often asked at Amazon):**
- *Cars can park in a bigger space?* Try its own type first, then larger ones in order.
- *Cars leave?* Add `removeCar(type)` → `slots[type]++` (guard against exceeding capacity).
- *Multiple entrances in parallel?* Make `addCar` atomic: `synchronized`, or `AtomicInteger.getAndUpdate` per type.

</details>

<details>
<summary><b>✅ Solution code (Java)</b></summary>

```java
public class DesignParkingSystem {

    static class ParkingSystem {
        private final int[] slots;

        public ParkingSystem(int big, int medium, int small) {
            slots = new int[]{0, big, medium, small};
        }

        public boolean addCar(int carType) {
            if (slots[carType] == 0) return false;
            slots[carType]--;
            return true;
        }
    }
}
```

</details>

<details>
<summary><b>🧪 What the 4 tests check</b></summary>

1. example: (1,1,0) add 1,2,3,1
2. no slots at all
3. fill 3 small slots exactly
4. types don't share slots

</details>

---

[Topic home](../README.md) · [concept.md](../concept.md) · [patterns.md](../patterns.md) · [Next →](../02-design-hashset/README.md)
