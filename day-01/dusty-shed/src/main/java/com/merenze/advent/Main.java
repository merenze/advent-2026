package com.merenze.advent;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var items = getItems(System.in);
        var amountToFind = 3;

        var factors = isReverseEnabled(args)
            ? findLeastFrequent(items, amountToFind)
            : findMostFrequent(items, amountToFind);

        var product = multiply(factors);

        System.out.println(product);
    }

    private static boolean isReverseEnabled(String[] args) {
        return args.length > 0 && args[0].equals("--reverse");
    }

    public static List<Integer> getItems(InputStream stream) {
        var items = new ArrayList<Integer>();
        var scanner = new Scanner(stream);
        while (scanner.hasNext()) {
            items.add(scanner.nextInt());
        }
        scanner.close();
        return items;
    }

    public static List<Integer> findMostFrequent(List<Integer> items, int amount) {
        return findTopByFrequency(items, amount, Map.Entry.comparingByValue(Comparator.reverseOrder()));
    }

    public static List<Integer> findLeastFrequent(List<Integer> items, int amount) {
        return findTopByFrequency(items, amount, Map.Entry.comparingByValue());
    }

    public static int multiply(List<Integer> factors) {
        var product = 1;
        for (var x : factors) {
            product *= x;
        }
        return product;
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

    private static List<Integer> findTopByFrequency(List<Integer> items, int amount, Comparator<Map.Entry<Integer, Integer>> comparator) {
        return getFrequencies(items).entrySet().stream()
            .sorted(comparator)
            .limit(amount)
            .map(Map.Entry::getKey)
            .toList();
    }
}