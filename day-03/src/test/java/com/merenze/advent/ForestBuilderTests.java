package com.merenze.advent;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class ForestBuilderTests {
    @ParameterizedTest
    @CsvSource({
        "3, 5",
        "9, 12",
        "1, 1",
        "15, 15"
    })
    void givenWidthAndHeight_whenBuild_thenForestHasExpectedWidthAndHeight(int width, int height) {
        var builder = new Forest.Builder(width, height);
        var forest = builder.build();

        assertEquals(width, forest.getWidth());
        assertEquals(height, forest.getHeight());
    }
}
