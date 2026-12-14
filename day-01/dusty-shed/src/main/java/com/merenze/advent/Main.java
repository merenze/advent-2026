package com.merenze.advent;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }

    public static int[] findMostFrequent(int[] items, int amount) {
        return getFrequencies(items).entrySet().stream()
            .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
            .limit(amount)
            .mapToInt(Map.Entry::getKey)
            .toArray();
    }

    private static HashMap<Integer, Integer> getFrequencies(int[] items) {
        var frequencies = new HashMap<Integer, Integer>();
        for (var i : items) {
            if (frequencies.containsKey(i)) {
                frequencies.put(i, frequencies.get(i) + 1);
            }
            else {
                frequencies.put(i, 1);
            }
        }
        return frequencies;
    }

}