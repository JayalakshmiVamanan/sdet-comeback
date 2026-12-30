package main.java.com.jaya.codingproblems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.google.common.collect.Maps.newHashMap;

public class FrequentFailingHashMap {
    public static void main(String[] args) {
        List<String> logs = Arrays.asList(
                "/login:200",
                "/checkout:500",
                "/login:401",
                "/checkout:500",
                "/search:200",
                "/payment:503",
                "/login:403"
        );

        System.out.println(mostFrequentlyFailingEndpoint(logs));
    }

    public static String mostFrequentlyFailingEndpoint(List<String> logs){
        Map<String, Integer> failureCount = new HashMap();
        for(String log : logs){
            String[] parts = log.split(":");
            String endpoint = parts[0];
            int statusCode = Integer.parseInt(parts[1]);

            if(statusCode>=400){
                failureCount.merge(endpoint,1, Integer::sum);
            }
        }

        return failureCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");
    }
}
