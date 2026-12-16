package com.merenze.advent;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

public class TestUtils {
    public static record CountCase(Forest forest, int expectedAmount) {}
    static void assertForestIsSize(Forest forest, int expectedWidth, int expectedHeight) {
        assertEquals(expectedWidth, forest.getWidth());
        assertEquals(expectedHeight, forest.getHeight());
    }

    record Location(int row, int col) {}

    static void assertForestHasTreesInExactlyLocations(Forest forest, List<Location> expectedLocations) {
        for (var row = 0; row < forest.getHeight(); row++) {
            for (var col = 0; col < forest.getWidth(); col++) {
                var expected = expectedLocations.contains(new Location(row, col));
                assertEquals(expected, forest.isTree(row, col));
            }
        }
    }
}
