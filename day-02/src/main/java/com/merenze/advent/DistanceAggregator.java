package com.merenze.advent;

import java.util.List;

public class DistanceAggregator {
    private Color startColor;

    public DistanceAggregator(Color startColor) {
        this.startColor = startColor;
    }

    public int getTotalDistance(List<Color> program) {
        var color = startColor;
        var distance = 0;
        for (int i = 0; i < program.size(); i++) {
            var to = program.get(i);
            distance += color.getDistanceToNext(to);
            color = to;
        }
        return distance;
    }
}
