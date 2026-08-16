package com.example.algorithms.learn;

import java.util.function.Function;

public class LambdaApplyMethod {
    // Phương thức nhận Function làm tham số
    public static int handleString(String input, Function<String, Integer> handler) {
        // Gọi apply để xử lý string
        return handler.apply(input);
    }

    public static void main(String[] args) {
        int len = handleString("xyzABC", s -> s.length()); // 6
        int vowels = handleString("Eureka",
                s -> (int) s.chars().filter(ch -> "aeiouAEIOU".indexOf(ch) >= 0).count()); // 3

        System.out.println("Độ dài xyzABC là: " + len); // Kết quả: 6
        System.out.println("Số nguyên âm của Eureka là: " + vowels); // Kết quả: 3
    }
}
