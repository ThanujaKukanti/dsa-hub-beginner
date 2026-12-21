import java.util.*;

/*
 * LeetCode 1672. Richest Customer Wealth  [Easy]
 * https://leetcode.com/problems/richest-customer-wealth/
 *
 * Full problem, hints, explanation and solution: README.md in this folder.
 * Write your code where it says TODO, then run this file:
 *     java RichestCustomerWealth.java
 * It runs every test (examples, edge cases, and [perf] tests) like LeetCode Submit.
 * The method signature matches LeetCode, so you can paste your solution there too.
 */
public class RichestCustomerWealth {

    public int maximumWealth(int[][] accounts) {
        // TODO: write your solution here
        int max = 0;
        for(int i = 0; i<accounts.length; i++){
            int cur = 0;
            for(int j = 0; j<accounts[i].length; j++){
                cur += accounts[i][j];
            }
            if(cur > max){
                max = cur;
            }
        }
        return max;
    }

    // ======================= TESTS - run this file to judge your code =======================
    public static void main(String[] args) {
        judgeStart("LeetCode 1672. Richest Customer Wealth");
        test("example 1: [[1,2,3],[3,2,1]]", () -> new RichestCustomerWealth().maximumWealth(new int[][]{{1, 2, 3}, {3, 2, 1}}), 6);
        test("example 2: [[1,5],[7,3],[3,5]]", () -> new RichestCustomerWealth().maximumWealth(new int[][]{{1, 5}, {7, 3}, {3, 5}}), 10);
        test("[[2,8,7],[7,1,3],[1,9,5]]", () -> new RichestCustomerWealth().maximumWealth(new int[][]{{2, 8, 7}, {7, 1, 3}, {1, 9, 5}}), 17);
        test("edge: one customer, one bank", () -> new RichestCustomerWealth().maximumWealth(new int[][]{{42}}), 42);
        test("richest is the last row", () -> new RichestCustomerWealth().maximumWealth(new int[][]{{1, 1}, {1, 1}, {50, 50}}), 100);
        int[][] big = new int[50][50];
        for (int[] r : big) Arrays.fill(r, 100);
        test("max size 50x50 of 100s", () -> new RichestCustomerWealth().maximumWealth(big), 5000);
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
