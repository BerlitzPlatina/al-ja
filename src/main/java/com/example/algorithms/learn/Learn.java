package com.example.algorithms.learn;

public class Learn {
    public int add(int a, int b) {
        return a + b;
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
