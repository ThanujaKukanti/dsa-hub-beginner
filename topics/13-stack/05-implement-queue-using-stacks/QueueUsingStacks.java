import java.util.*;

/*
 * LeetCode 232. Implement Queue using Stacks  [Easy]
 * https://leetcode.com/problems/implement-queue-using-stacks/
 *
 * Full problem, hints, explanation and solution: README.md in this folder.
 * Write your code where it says TODO, then run this file:
 *     java QueueUsingStacks.java
 * It runs every test (examples, edge cases, and [perf] tests) like LeetCode Submit.
 * The method signature matches LeetCode, so you can paste your solution there too.
 */
public class QueueUsingStacks {

    static class MyQueue {
        // TODO: write your solution here
        // add the fields you need (two stacks)

        public MyQueue() {
        }

        public void push(int x) {
            // TODO: write your solution here
        }

        public int pop() {
            // TODO: write your solution here
            return -1;
        }

        public int peek() {
            // TODO: write your solution here
            return -1;
        }

        public boolean empty() {
            // TODO: write your solution here
            return true;
        }
    }

    // ======================= TESTS - run this file to judge your code =======================
    public static void main(String[] args) {
        judgeStart("LeetCode 232. Implement Queue using Stacks");
        test("example: push 1,2; peek; pop; empty", () -> {
            MyQueue q = new MyQueue();
            q.push(1); q.push(2);
            return List.of(q.peek(), q.pop(), q.empty() ? 1 : 0);
        }, List.of(1, 1, 0));
        test("FIFO order with interleaved pushes", () -> {
            MyQueue q = new MyQueue();
            List<Integer> out = new ArrayList<>();
            q.push(1); q.push(2); q.push(3);
            out.add(q.pop());
            q.push(4);
            out.add(q.pop()); out.add(q.pop()); out.add(q.pop());
            return out;
        }, List.of(1, 2, 3, 4));
        test("empty() on a new queue", () -> new MyQueue().empty(), true);
        test("empty after all pops", () -> {
            MyQueue q = new MyQueue();
            q.push(5); q.pop();
            return q.empty();
        }, true);
        test("[perf] 300000 mixed operations (needs amortised O(1))", () -> {
            MyQueue q = new MyQueue();
            long sum = 0;
            for (int i = 0; i < 100_000; i++) { q.push(i % 10); q.push(i % 7); sum += q.pop(); sum += q.peek(); }
            return sum > 0;
        }, true, 1500);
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
