package com.org.intltd;

import java.util.Arrays;
import java.util.Random;
import java.util.stream.IntStream;

public class AwsSctManagerTest {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        int n = 10;
        Random rand = new Random();

        // Example arrays
        int[] arr1 = IntStream.generate(() -> rand.nextInt(10000)).limit(n).toArray();
        int[] arr2 = IntStream.generate(() -> rand.nextInt(10000)).limit(n).toArray();
        System.out.println("First array: " + Arrays.toString(arr1));
        System.out.println("Second array: " + Arrays.toString(arr2));
        // Merge arrays using Java 8 Streams
        int[] merged = IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2))
                .toArray();
        System.out.println("merged array: " + Arrays.toString(merged));
        // Sort the merged array
        Arrays.sort(merged);

        // Find median
        double median;
        int len = merged.length;
        if (len % 2 == 0) {
            median = (merged[len/2 - 1] + merged[len/2]) / 2.0;
        } else {
            median = merged[len/2];
        }

        System.out.println("Median of merged array: " + median);
    }
}