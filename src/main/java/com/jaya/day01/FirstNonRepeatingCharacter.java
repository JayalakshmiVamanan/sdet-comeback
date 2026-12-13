package com.jaya.day01;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/***
 * first non-repeating character.** Given a string, return the first character that appears only once. If there isn't one, return `null`.
 *
 * - `"automation"` → `u`
 * - `"aabb"` → `null`
 */
public class FirstNonRepeatingCharacter {

    public static Character findFirstNonRepeating(String input){
        if(input == null || input.isEmpty()){
            return null;
        }

        Map<Character, Long> charCount = input.chars()
                .mapToObj(c ->(char)c)
                .collect(Collectors.groupingBy(
                        Function.identity(), LinkedHashMap::new,
                        Collectors.counting()
                ));

        return charCount.entrySet()
                .stream()
                .filter(entry -> entry.getValue() ==1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }


    public static void main(String[] args) {
        System.out.println(findFirstNonRepeating("swiss"));
        System.out.println(findFirstNonRepeating("programming"));
        System.out.println(findFirstNonRepeating("aabbcc"));
        System.out.println(findFirstNonRepeating("hello"));
    }

}
