package com.jaya.day01;


import java.util.*;
import java.util.stream.*;

public class JavaRefresh {

    enum Status {PASSED, FAILED, SKIPPED}

    record TestResult(String name, String suite, Status status, long durationMs) {
        TestResult {
            if (durationMs < 0) throw new IllegalArgumentException("duration cannot be negative");
        }
    }

    public static void main(String[] args) {
        List<TestResult> results = List.of(
                new TestResult("loginValidUser", "login", Status.PASSED, 1200),
                new TestResult("loginInvalidPassword", "login", Status.PASSED, 950),
                new TestResult("loginLockedUser", "login", Status.FAILED, 3100),
                new TestResult("addToCart", "cart", Status.PASSED, 2100),
                new TestResult("removeFromCart", "cart", Status.SKIPPED, 0),
                new TestResult("cartBadgeCount", "cart", Status.PASSED, 800),
                new TestResult("checkoutHappyPath", "checkout", Status.FAILED, 5400),
                new TestResult("checkoutMissingZip", "checkout", Status.PASSED, 2600),
                new TestResult("checkoutTotalTax", "checkout", Status.FAILED, 4100),
                new TestResult("logout", "login", Status.PASSED, 700)
        );

        // E1 ... E7 go here
        /***
         * **E1.** Count the results by status. The result type should be `Map<Status, Long>`.
         * **E2.** Print the pass rate as a percentage with 2 decimals. Then work it out a second way, leaving SKIPPED out of the total.
         * **E3.** Get the names of the 3 slowest tests, slowest first.
         * **E4.** Get the failed test names grouped by suite. The result type should be `Map<String, List<String>>`.
         * **E5.** Find the first FAILED test in the `checkout` suite and print its name. If there isn't one, print `none`. Then try the same for the `cart` suite.
         * **E6.** Write `static String label(Status s)` using a switch expression. It should return `PASS`, `FAIL` or `SKIP`, with no `default` branch. Print one line per test in the format `[FAIL] checkoutHappyPath (5400 ms)`.
         * **E7.** Build a login JSON payload with a text block and `.formatted("standard_user", "secret_sauce")`, then print it.
         * **Bonus.** Get the total duration per suite as `Map<String, Long>`, using `Collectors.summingLong`.
         * E1: {PASSED=6, FAILED=3, SKIPPED=1}. The order of the keys may differ.
         * E2: 60.00%. With SKIPPED left out: 66.67%.
         * E3: [checkoutHappyPath, checkoutTotalTax, loginLockedUser]
         * E4: {login=[loginLockedUser], checkout=[checkoutHappyPath, checkoutTotalTax]}
         * E5: checkoutHappyPath, then none for the cart suite
         * Bonus: login=5950, cart=2900, checkout=12100
         ***/

        Map<Status, Long> result = results.stream().collect(Collectors.groupingBy(TestResult::status, Collectors.counting()));
        System.out.println(result);


        long pass_count = result.get(Status.PASSED);
        long fail_count = result.get(Status.FAILED);
        long skip_count = result.get(Status.SKIPPED);
        long total_tests = pass_count + fail_count + skip_count;
        double pass_rate_includingSkipped = ((double) pass_count / total_tests) * 100;
        double pass_rate_withoutSkipped = ((double) pass_count / (total_tests - skip_count) * 100);
        System.out.printf("%.2f", pass_rate_includingSkipped);
        System.out.printf("\nWith SKIPPED left out: %.2f\n", pass_rate_withoutSkipped);

        String slowest = results.stream().sorted(Comparator.comparing(TestResult::durationMs).reversed()).limit(3)
                .map(TestResult::name).collect(Collectors.joining(" ,", "[ ", " ]"));
        System.out.println(slowest);

        // Get the failed test names grouped by suite. The result type should be `Map<String, List<String>>`.

       Map<String, List<String>> failedTestSuite =results.stream().filter(failed_tests -> failed_tests.status.equals(Status.FAILED)).collect(Collectors.groupingBy(TestResult::suite,Collectors.mapping(TestResult::name, Collectors.toList())));
        System.out.println(failedTestSuite);

        //**E5.** Find the first FAILED test in the `checkout` suite and print its name. If there isn't one, print `none`. Then try the same for the `cart` suite.
        Optional<String> opt= results.stream()
                .filter(firstFailed -> firstFailed.suite().equals("cart") && firstFailed.status.equals(Status.FAILED))
                .map(firstFailed -> firstFailed.name).findFirst();

        String firstFailed = opt.orElse("none");
        System.out.println(firstFailed);

        results.forEach(r-> System.out.printf("[%s] %s (%d ms)%n", label(r.status), r.name, r.durationMs));

        String payload = """
                {
                    "username": "%s",
                    "password": "%s"
                }
                """.formatted("standard_user", "secret_sauce");
        System.out.println(payload);

        //Map<String, Long> totalDuration = results.stream().collect(Collectors.groupingBy(TestResult::suite).C);

    }

    //* **E6.** Write `static String label(Status s)` using a switch expression. It should return `PASS`, `FAIL` or `SKIP`, with no `default` branch. Print one line per test in the format `[FAIL] checkoutHappyPath (5400 ms)`.
    static String label(Status s){
         String label = switch (s){
             case PASSED -> "PASS";
             case FAILED -> "FAIL";
             case SKIPPED -> "SKIP";
         };
           return label;
        }
    }


