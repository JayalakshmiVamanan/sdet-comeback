package com.jaya.day02;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    static int[] twoSum(int[] nums, int target){
        Map<Integer, Integer> seen = new HashMap<>();
        for(int i =0; i< nums.length; i++){
            int need = target - nums[i];
            if(seen.containsKey(need))
                return new int[]{seen.get(need),i};
            seen.put(nums[i], i);
        }
        throw new IllegalArgumentException("No solution");
    }


    public static void main(String[] args) {
        int[] result = twoSum(new int[]{2, 7, 11, 15},9);
        for(int i :result)
            System.out.println(i);
    }
}
