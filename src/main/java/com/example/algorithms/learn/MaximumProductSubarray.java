package com.example.algorithms.learn;
// Find the contiguous subarray within an array (containing at least one number) which has the largest product.

import java.util.ArrayList;
import java.util.List;

// For example, given the array [2,3,-2,4],
// the contiguous subarray [2,3] has the largest product = 6.
public class MaximumProductSubarray {
    public int maxProduct(int[] nums) {
        List<Integer> subArray = new ArrayList<Integer>();
        int max = 0;
        int count = 0;
        for (int i : nums) {
            if (subArray.isEmpty()) {
                max++;
                subArray.add(i);
            } else {
                if (Math.abs(i) == Math.abs(nums[count - 1])) {
                    subArray.add(i);
                    max = Math.abs(max * i);
                } else {
                    subArray.clear();
                    subArray.add(i);
                    max = 1;
                }
            }
        }
        return 0;
    }
}
