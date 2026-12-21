import java.util.*;

/*
 * LeetCode 705. Design HashSet  [Easy]
 * https://leetcode.com/problems/design-hashset/
 *
 * Full problem, hints, explanation and solution: README.md in this folder.
 * Write your code where it says TODO, then run this file:
 *     java DesignHashSet.java
 * It runs every test (examples, edge cases, and [perf] tests) like LeetCode Submit.
 * The method signature matches LeetCode, so you can paste your solution there too.
 */
public class DesignHashSet {

    static class MyHashSet {
        // TODO: write your solution here
        // add the fields you need (no HashSet / HashMap!)

        @SuppressWarnings("unchecked")
        public MyHashSet() {
            // TODO: write your solution here
        }

        public void add(int key) {
            // TODO: write your solution here
        }

        public void remove(int key) {
            // TODO: write your solution here
        }

        public boolean contains(int key) {
            // TODO: write your solution here
            return false;
        }
    }

    // ======================= TESTS - run this file to judge your code =======================
    public static void main(String[] args) {
        judgeStart("LeetCode 705. Design HashSet");
        test("example sequence", () -> {
            MyHashSet s = new MyHashSet();
            List<Boolean> out = new ArrayList<>();
            s.add(1); s.add(2);
            out.add(s.contains(1)); out.add(s.contains(3));
            s.add(2);
            out.add(s.contains(2));
            s.remove(2);
            out.add(s.contains(2));
            return out;
        }, List.of(true, false, true, false));
        test("remove a key that isn't there", () -> {
            MyHashSet s = new MyHashSet();
            s.remove(5);
            s.add(5); s.remove(5); s.remove(5);
            return s.contains(5);
        }, false);
        test("colliding keys (0 and 10007 and 20014 if you use 10007 buckets)", () -> {
            MyHashSet s = new MyHashSet();
            s.add(0); s.add(10007); s.add(20014);
            s.remove(10007);
            return List.of(s.contains(0), s.contains(10007), s.contains(20014));
        }, List.of(true, false, true));
        test("boundary keys 0 and 1000000", () -> {
            MyHashSet s = new MyHashSet();
            s.add(0); s.add(1_000_000);
            return List.of(s.contains(0), s.contains(1_000_000), s.contains(999_999));
        }, List.of(true, true, false));
        test("[perf] 10^4 adds + 10^4 lookups", () -> {
            MyHashSet s = new MyHashSet();
            for (int i = 0; i < 10_000; i++) s.add(i * 97);
            int found = 0;
            for (int i = 0; i < 10_000; i++) if (s.contains(i * 97)) found++;
            return found;
        }, 10_000, 1500);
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
