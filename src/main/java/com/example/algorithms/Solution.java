package com.example.algorithms;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    /*
     * Giả sử max là 1 cột đầu và cuối, Mục tiêu là tìm ra 2 cột có độ dài lớn min của 2 cột đầu
     */
    public int maxArea1(int[] height) {
        int length = height.length;
        int range = length - 1;
        int maxArea = 0;

        for (int i = 0; i < range; i++) {
            int width = range - i;
            if (height[i] > height[range]) {
                maxArea = Math.max(maxArea, height[range] * width);
                range--;
                i--;
            } else {
                maxArea = Math.max(maxArea, height[i] * width);
            }

        }

        return maxArea;
    }

    public int maxArea(int[] height) {
        int maxWater = 0;
        int start = 0;
        int end = height.length - 1;
        int area;
        while (start < end) {
            int lowest = height[start] < height[end] ? height[start] : height[end];
            area = lowest * (end - start);
            maxWater = maxWater > area ? maxWater : area;
            while (start < end && height[start] <= lowest)
                start++;
            while (end > start && height[end] <= lowest)
                end--;
        }

        return maxWater;
    }

    public String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];
        for (int index = 1; index < strs.length; index++) {
            while (strs[index].indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
                System.out.println(strs[index].indexOf(prefix));
            }
        }
        return prefix;
    }

    public String[] similarPrefix(String str1, String str2) {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < str1.length(); i++) {
            if (str2.indexOf(str1.charAt(i)) != -1) {
                StringBuilder element = new StringBuilder();
                int j = i;
                while ((j - i) < str2.length() && j < str1.length()) {
                    if (str2.indexOf(str1.charAt(j)) != -1) {
                        element.append(str1.charAt(j));
                    } else {
                        break;
                    }
                    j++;
                }
                i = j;
                result.add(element.toString());
            }
        }

        System.out.println(result.toString());

        return result.toArray(new String[result.size()]);
    }

    public List<List<Integer>> threeSum(int[] nums) {
        for (int i : nums) {
            System.out.println(i);
        }
        return null;
    }

    public int calSum(int num, int sum, int[] nums) {
        return sum - num;
    }
}
