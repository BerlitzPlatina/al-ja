package com.example.algorithms.string;

public class LengthOfLastWord {
    public static int lengthOfLastWord(String s) {
        int count = 0;
        int prevCount = 0;
        // detect last space
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                prevCount = count != 0 ? count : prevCount;
                count = 0;
            } else {
                count++;
            }
        }
        return count != 0 ? count : prevCount;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLastWord("luffy is still joyboy"));
    }
}
