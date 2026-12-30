package com.jaya.day02;
import com.jaya.data.*;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/***
 * **E1.** Read both files and print each case. The two lists should be equal: `csvCases.equals(jsonCases)` → `true`. This works because records compare by value.
 * **E2.** Count the cases per `Expected` value, using `groupingBy` from Day 1.
 * **E3.** Get only the negative cases (everything except `SUCCESS`) using a stream filter.
 * **E4.** Break the CSV on purpose:
 * - Add the line `standard_user,secret_sauce`, run it, and read the error.
 * - Then change a value to `SUCCES` (spelt wrong) and run it again.
 * - Put the file back the way it was.
 * **E5.** Turn the list into the `Object[][]` that a TestNG `@DataProvider` needs. You'll use this on Day 4.
 */

public class Day2Demo {
    public static void main(String[] args) {

        List<LoginCase> csvLoginCase = CsvReader.readLoginCases(Path.of("src/test/resources/testdata/users.csv"));
        List<LoginCase> jsonLoginCase = JsonReader.readLoginCases(Path.of("src/test/resources/testdata/users.json"));
        System.out.println("-----E1----------");
        System.out.println(csvLoginCase.equals(jsonLoginCase));
        csvLoginCase.forEach(System.out::println);

        jsonLoginCase.forEach(System.out::println);

        //E2
        System.out.println("-----E2----------");
        Map<Expected, List<LoginCase>> groupedEmployees = csvLoginCase.stream().collect(Collectors.groupingBy(LoginCase::expected));
        groupedEmployees.forEach((expected, cases) -> System.out.println(cases));

        //E3
        System.out.println("-----E3----------");
        csvLoginCase.stream().filter(c -> !c.expected().equals(Expected.SUCCESS) ).forEach(System.out::println);

        //E5
       Object[][] rows = csvLoginCase.stream()
               .map(c -> new Object[]{c})
               .toArray(Object[][]::new);


    }
}
