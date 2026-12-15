package com.merenze.advent;

public enum Color {
    RED,
    ORANGE,
    YELLOW,
    GREEN,
    BLUE,
    VIOLET;

    public int getDistanceToNext(Color to) {
        var length = values().length;
        // Shift the range up by one to ensure distance to same color == length
        var distance = ((length + to.ordinal() - ordinal() - 1) % length) + 1;
        return distance;
    }
}
