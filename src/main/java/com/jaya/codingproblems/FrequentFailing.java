package main.java.com.jaya.codingproblems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequentFailing {

    public static String mostFrequentlyFailingEndpoint(List<String> logs){
        return logs.stream()
                .map(log ->log.split(":"))
                .filter(parts -> Integer.parseInt(parts[1])>=400)
                .collect(Collectors.groupingBy(parts-> parts[0],Collectors.counting()))
                .entrySet()
                .stream().max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");
    }

    public static void main(String[] args) {
        List<String> logs = Arrays.asList(
                "login:200",
                "checkout:500",
                "login:401",
                "checkout:500",
                "search:200",
                "payment:503",
                "login:403"
        );
    }
}
