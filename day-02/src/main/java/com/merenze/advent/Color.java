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
        if (to == this) {
            return length;
        }
        var distance = (length + to.ordinal() - ordinal()) % length;
        return distance;
    }
}
