import java.util.*;

/*
 * LeetCode 905. Sort Array By Parity  [Easy]
 * https://leetcode.com/problems/sort-array-by-parity/
 *
 * Full problem, hints, explanation and solution: README.md in this folder.
 * Write your code where it says TODO, then run this file:
 *     java SortArrayByParity.java
 * It runs every test (examples, edge cases, and [perf] tests) like LeetCode Submit.
 * The method signature matches LeetCode, so you can paste your solution there too.
 */
public class SortArrayByParity {

    public int[] sortArrayByParity(int[] nums) {
        // TODO: write your solution here
        return nums;
    }

    // ======================= TESTS - run this file to judge your code =======================
    public static void main(String[] args) {
        judgeStart("LeetCode 905. Sort Array By Parity");
        testValid("example 1: [3,1,2,4]", () -> new SortArrayByParity().sortArrayByParity(new int[]{3, 1, 2, 4}),
                got -> valid(new int[]{3, 1, 2, 4}, (int[]) got), "evens first, then odds, same numbers");
        testValid("example 2: [0]", () -> new SortArrayByParity().sortArrayByParity(new int[]{0}),
                got -> valid(new int[]{0}, (int[]) got), "[0]");
        testValid("all odd [1,3,5]", () -> new SortArrayByParity().sortArrayByParity(new int[]{1, 3, 5}),
                got -> valid(new int[]{1, 3, 5}, (int[]) got), "same numbers");
        testValid("all even [2,4,6]", () -> new SortArrayByParity().sortArrayByParity(new int[]{2, 4, 6}),
                got -> valid(new int[]{2, 4, 6}, (int[]) got), "same numbers");
        testValid("odds then evens [1,1,2,2]", () -> new SortArrayByParity().sortArrayByParity(new int[]{1, 1, 2, 2}),
                got -> valid(new int[]{1, 1, 2, 2}, (int[]) got), "evens first");
        judgeEnd();
    }

    static boolean valid(int[] input, int[] out) {
        if (out == null || out.length != input.length) return false;
        int[] a = input.clone(), b = out.clone();
        Arrays.sort(a);
        Arrays.sort(b);
        if (!Arrays.equals(a, b)) return false;            // same multiset of numbers
        boolean seenOdd = false;
        for (int x : out) {
            if (x % 2 == 1) seenOdd = true;
            else if (seenOdd) return false;                // an even after an odd
        }
        return true;
    }

    // =====================================================================
    //  MINI JUDGE - works like LeetCode "Submit". You don't need to edit it.
    // =====================================================================
    private static int judgePassed = 0, judgeTotal = 0;
    private static String judgeFirstFail = null;

    private static void judgeStart(String title) {
        System.out.println();
        System.out.println("Running all tests for: " + title);
        System.out.println("------------------------------------------------------------------");
    }

    /** Runs one test: compares the result with the expected value. Default time limit 2 s. */
    private static void test(String name, java.util.concurrent.Callable<Object> run, Object expected) {
        test(name, run, expected, 2000);
    }

    private static void test(String name, java.util.concurrent.Callable<Object> run, Object expected, long limitMs) {
        judgeRun(name, run, got -> judgeEquals(got, expected), judgeShow(expected), limitMs);
    }

    /** Runs one test where several answers are valid: the checker decides. */
    private static void testValid(String name, java.util.concurrent.Callable<Object> run,
                                  java.util.function.Predicate<Object> checker, String whatIsExpected) {
        judgeRun(name, run, checker, whatIsExpected, 2000);
    }

    private static void judgeRun(String name, java.util.concurrent.Callable<Object> run,
                                 java.util.function.Predicate<Object> ok, String expectedText, long limitMs) {
        judgeTotal++;
        java.util.concurrent.ExecutorService ex = java.util.concurrent.Executors.newSingleThreadExecutor(r -> {
            Thread t = new Thread(null, r, "judge", 1L << 28);   // big stack: deep recursion is fine
            t.setDaemon(true);
            return t;
        });
        String verdict;
        long t0 = System.nanoTime();
        java.util.concurrent.Future<Object> f = ex.submit(run);
        try {
            Object got = f.get(limitMs, java.util.concurrent.TimeUnit.MILLISECONDS);
            long ms = (System.nanoTime() - t0) / 1_000_000;
            boolean good;
            try { good = ok.test(got); } catch (RuntimeException e) { good = false; }
            if (good) { judgePassed++; verdict = "PASS (" + ms + " ms)"; }
            else verdict = "FAIL  Wrong Answer\n            expected: " + expectedText + "\n            got     : " + judgeShow(got);
        } catch (java.util.concurrent.TimeoutException e) {
            f.cancel(true);
            verdict = "FAIL  Time Limit Exceeded (over " + limitMs + " ms) - too slow, or an infinite loop";
        } catch (java.util.concurrent.ExecutionException e) {
            Throwable c = e.getCause();
            String where = "";
            for (StackTraceElement el : c.getStackTrace()) {
                if (el.getFileName() != null && el.getFileName().endsWith(".java") && !el.getClassName().startsWith("java")) {
                    where = "  (line " + el.getLineNumber() + ")";
                    break;
                }
            }
            verdict = "FAIL  Runtime Error: " + c + where;
        } catch (InterruptedException e) {
            verdict = "FAIL  interrupted";
        }
        ex.shutdownNow();
        if (!verdict.startsWith("PASS") && judgeFirstFail == null) judgeFirstFail = "Test " + judgeTotal + ": " + name;
        System.out.printf("  %-4s %-48s %s%n", judgeTotal + ".", name, verdict);
    }

    private static void judgeEnd() {
        System.out.println("------------------------------------------------------------------");
        if (judgePassed == judgeTotal) {
            System.out.println("  ACCEPTED   " + judgePassed + " / " + judgeTotal + " tests passed");
        } else {
            System.out.println("  NOT ACCEPTED   " + judgePassed + " / " + judgeTotal + " tests passed");
            System.out.println("  First failing -> " + judgeFirstFail);
        }
        System.out.println();
        System.exit(judgePassed == judgeTotal ? 0 : 1);
    }

    private static boolean judgeEquals(Object a, Object b) {
        if (a instanceof Double && b instanceof Double) return Math.abs((Double) a - (Double) b) < 1e-5;
        return java.util.Objects.deepEquals(a, b);
    }

    private static String judgeShow(Object o) {
        String s;
        if (o instanceof String) s = "\"" + o + "\"";
        else if (o instanceof Character) s = "'" + o + "'";
        else {
            s = java.util.Arrays.deepToString(new Object[]{o});
            s = s.substring(1, s.length() - 1);
        }
        return s.length() > 300 ? s.substring(0, 300) + " ...(" + s.length() + " chars)" : s;
    }
}
