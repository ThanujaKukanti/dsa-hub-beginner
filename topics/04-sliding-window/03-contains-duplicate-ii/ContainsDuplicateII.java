import java.util.*;

/*
 * LeetCode 219. Contains Duplicate II  [Easy]
 * https://leetcode.com/problems/contains-duplicate-ii/
 *
 * Full problem, hints, explanation and solution: README.md in this folder.
 * Write your code where it says TODO, then run this file:
 *     java ContainsDuplicateII.java
 * It runs every test (examples, edge cases, and [perf] tests) like LeetCode Submit.
 * The method signature matches LeetCode, so you can paste your solution there too.
 */
public class ContainsDuplicateII {

    public boolean containsNearbyDuplicate(int[] nums, int k) {
        // TODO: write your solution here
        return false;
    }

    // ======================= TESTS - run this file to judge your code =======================
    public static void main(String[] args) {
        judgeStart("LeetCode 219. Contains Duplicate II");
        test("example 1: [1,2,3,1], k=3", () -> new ContainsDuplicateII().containsNearbyDuplicate(new int[]{1, 2, 3, 1}, 3), true);
        test("example 2: [1,0,1,1], k=1", () -> new ContainsDuplicateII().containsNearbyDuplicate(new int[]{1, 0, 1, 1}, 1), true);
        test("example 3: [1,2,3,1,2,3], k=2", () -> new ContainsDuplicateII().containsNearbyDuplicate(new int[]{1, 2, 3, 1, 2, 3}, 2), false);
        test("edge: k=0", () -> new ContainsDuplicateII().containsNearbyDuplicate(new int[]{1, 1}, 0), false);
        test("distance exactly k: [5,1,2,5], k=3", () -> new ContainsDuplicateII().containsNearbyDuplicate(new int[]{5, 1, 2, 5}, 3), true);
        test("distance k+1: [5,1,2,3,5], k=3", () -> new ContainsDuplicateII().containsNearbyDuplicate(new int[]{5, 1, 2, 3, 5}, 3), false);
        int n = 1_000_000;
        int[] big = new int[n];
        for (int i = 0; i < n; i++) big[i] = i % 500_000;         // duplicates exactly 500000 apart
        test("[perf] n=1000000, k=499999 (no hit, needs O(n))", () -> new ContainsDuplicateII().containsNearbyDuplicate(big, 499_999), false, 1500);
        test("[perf] n=1000000, k=500000 (hit)", () -> new ContainsDuplicateII().containsNearbyDuplicate(big, 500_000), true, 1500);
        judgeEnd();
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
