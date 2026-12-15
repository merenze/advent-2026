package com.merenze.advent;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class ColorTests {
    @Test
    public void colorsFollowCycleOrder() {
        assertArrayEquals(
            new Color[]{ Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.BLUE, Color.VIOLET },
            Color.values()
        );
    }

    @ParameterizedTest
    @CsvSource({
        "RED, ORANGE, 1",
        "RED, YELLOW, 2",
        "RED, GREEN, 3",
        "RED, BLUE, 4",
        "RED, VIOLET, 5",
        "RED, RED, 6",
        "ORANGE, YELLOW, 1",
        "ORANGE, GREEN, 2",
        "ORANGE, BLUE, 3",
        "ORANGE, VIOLET, 4",
        "ORANGE, RED, 5",
        "ORANGE, ORANGE, 6",
        "YELLOW, GREEN, 1",
        "YELLOW, BLUE, 2",
        "YELLOW, VIOLET, 3",
        "YELLOW, RED, 4",
        "YELLOW, ORANGE, 5",
        "YELLOW, YELLOW, 6",
        "GREEN, BLUE, 1",
        "GREEN, VIOLET, 2",
        "GREEN, RED, 3",
        "GREEN, ORANGE, 4",
        "GREEN, YELLOW, 5",
        "GREEN, GREEN, 6",
        "BLUE, VIOLET, 1",
        "BLUE, RED, 2",
        "BLUE, ORANGE, 3",
        "BLUE, YELLOW, 4",
        "BLUE, GREEN, 5",
        "BLUE, BLUE, 6",
        "VIOLET, RED, 1",
        "VIOLET, ORANGE, 2",
        "VIOLET, YELLOW, 3",
        "VIOLET, GREEN, 4",
        "VIOLET, BLUE, 5",
        "VIOLET, VIOLET, 6"
    })
    void givenColors_distanceToNext_returnsExpectedDistance(Color from, Color to, int expected) {
        var actual = from.getDistanceToNext(to);
        assertEquals(expected, actual);
    }
}
