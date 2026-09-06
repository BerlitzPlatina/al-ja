package com.example.algorithms.learn;

import java.util.Arrays;

public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == target - nums[j]) {
                    return new int[] { nums[i], nums[j] };
                }
            }
        }
        return new int[] {};
    }

    public static void main(String[] args) {
        int[] nums = { -1, 3, 5, 6 };
        int target = 8;
        System.out.println(Arrays.toString(twoSum(nums, target)));
    }
}
