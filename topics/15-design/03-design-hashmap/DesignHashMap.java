import java.util.*;

/*
 * LeetCode 706. Design HashMap  [Easy]
 * https://leetcode.com/problems/design-hashmap/
 *
 * Full problem, hints, explanation and solution: README.md in this folder.
 * Write your code where it says TODO, then run this file:
 *     java DesignHashMap.java
 * It runs every test (examples, edge cases, and [perf] tests) like LeetCode Submit.
 * The method signature matches LeetCode, so you can paste your solution there too.
 */
public class DesignHashMap {

    static class MyHashMap {
        // TODO: write your solution here
        // add the fields you need (no HashMap!)

        public MyHashMap() {
        }

        public void put(int key, int value) {
            // TODO: write your solution here
        }

        public int get(int key) {
            // TODO: write your solution here
            return -1;
        }

        public void remove(int key) {
            // TODO: write your solution here
        }
    }

    // ======================= TESTS - run this file to judge your code =======================
    public static void main(String[] args) {
        judgeStart("LeetCode 706. Design HashMap");
        test("example sequence", () -> {
            MyHashMap m = new MyHashMap();
            List<Integer> out = new ArrayList<>();
            m.put(1, 1); m.put(2, 2);
            out.add(m.get(1)); out.add(m.get(3));
            m.put(2, 1);
            out.add(m.get(2));
            m.remove(2);
            out.add(m.get(2));
            return out;
        }, List.of(1, -1, 1, -1));
        test("update keeps one entry", () -> {
            MyHashMap m = new MyHashMap();
            m.put(7, 1); m.put(7, 2); m.put(7, 3);
            m.remove(7);
            return m.get(7);
        }, -1);
        test("colliding keys stay separate", () -> {
            MyHashMap m = new MyHashMap();
            m.put(3, 30); m.put(10010, 40); m.put(20017, 50);
            m.remove(10010);
            return List.of(m.get(3), m.get(10010), m.get(20017));
        }, List.of(30, -1, 50));
        test("value 0 is a real value", () -> {
            MyHashMap m = new MyHashMap();
            m.put(4, 0);
            return m.get(4);
        }, 0);
        test("boundaries key 0 and 1000000", () -> {
            MyHashMap m = new MyHashMap();
            m.put(0, 1_000_000); m.put(1_000_000, 0);
            return List.of(m.get(0), m.get(1_000_000));
        }, List.of(1_000_000, 0));
        test("[perf] 10^5 puts + 10^5 gets", () -> {
            MyHashMap m = new MyHashMap();
            for (int i = 0; i < 100_000; i++) m.put(i * 7, i);
            long sum = 0;
            for (int i = 0; i < 100_000; i++) sum += m.get(i * 7);
            return sum;
        }, 4_999_950_000L, 1500);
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
