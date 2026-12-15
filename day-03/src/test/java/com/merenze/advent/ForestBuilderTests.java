package com.merenze.advent;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class ForestBuilderTests {

    @ParameterizedTest
    @CsvSource({
        "0, 3",
        "-15, 4",
        "23, 0",
        "9, -9"
    })
    void givenNonPositveWidthOrHeight_whenConstructed_throwsIllegalArgumentException(int width, int height) {
        assertThrows(IllegalArgumentException.class, () -> {
            new Forest.Builder(width, height);
        });
    }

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
