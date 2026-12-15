package com.merenze.advent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;

public class ProgramRearranger {
    private final List<Color> order;

    public ProgramRearranger(Color startColor) {
        var comparator = Comparator.comparingInt(startColor::getDistanceToNext).reversed();
        order = Arrays.stream(Color.values()).sorted(comparator).toList();
    }

    public List<Color> getRearranged(List<Color> original) {
        var occurrences = getOccurrences(original);
        var rearranged = expandCounts(occurrences);
        return rearranged;
    }

    private EnumMap<Color, Integer> getOccurrences(List<Color> colors) {
        var occurrences = new EnumMap<Color, Integer>(Color.class);
        for (var color : colors) {
            incrementCount(occurrences, color);
        }
        return occurrences;
    }

    private ArrayList<Color> expandCounts(EnumMap<Color, Integer> counts) {
        var expanded = new ArrayList<Color>();
        for (var color : order) {
            var count = counts.getOrDefault(color, 0);
            expanded.addAll(Collections.nCopies(count, color));
        }
        return expanded;
    }

    private static void incrementCount(EnumMap<Color, Integer> occurrences, Color color) {
        var lastCount = occurrences.containsKey(color) ? occurrences.get(color) : 0;
        occurrences.put(color, lastCount + 1);
    }
}
