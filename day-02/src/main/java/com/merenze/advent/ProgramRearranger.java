package com.merenze.advent;

import java.util.Comparator;
import java.util.List;

public class ProgramRearranger {
    private final Comparator<Color> comparator;

    public ProgramRearranger(Color startColor) {
        comparator = Comparator.comparingInt(startColor::getDistanceToNext).reversed();
    }

    public List<Color> getRearranged(List<Color> original) {
        return original.stream().sorted(comparator).toList();
    }
}
