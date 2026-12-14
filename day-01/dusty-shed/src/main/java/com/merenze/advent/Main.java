package com.merenze.advent;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        var items = new ArrayList<Integer>();
        var scanner = new Scanner(System.in);
        while (scanner.hasNext()) {
            items.add(scanner.nextInt());
        }
    }

    public static List<Integer> findMostFrequent(List<Integer> items, int amount) {
        return getFrequencies(items).entrySet().stream()
            .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
            .limit(amount)
            .map(Map.Entry::getKey)
            .toList();
    }

    private static HashMap<Integer, Integer> getFrequencies(List<Integer> items) {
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