package com.merenze.advent;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class DistanceAggregatorTests {
    record GetTotalDistanceCase(Color startColor, List<Color> program, int expectedDistance) {}

    static Stream<GetTotalDistanceCase> getTotalDistanceCases() {
        return Stream.of(
            new GetTotalDistanceCase(Color.RED, List.of(Color.RED, Color.RED, Color.YELLOW), 14),
            new GetTotalDistanceCase(Color.GREEN, List.of(Color.RED, Color.RED, Color.YELLOW), 11),
            new GetTotalDistanceCase(Color.RED, List.of(Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.BLUE, Color.VIOLET), 11),
            new GetTotalDistanceCase(Color.RED, List.of(Color.VIOLET, Color.BLUE, Color.GREEN, Color.YELLOW, Color.ORANGE, Color.RED), 30),
            new GetTotalDistanceCase(Color.RED, List.of(Color.VIOLET, Color.VIOLET, Color.VIOLET, Color.VIOLET, Color.VIOLET, Color.VIOLET), 35)
        );
    }

    @ParameterizedTest
    @MethodSource("getTotalDistanceCases")
    void givenStartColorAndProgram_getTotalDistance_computesCorrectTotalDistance(GetTotalDistanceCase testCase) {
        var aggregator = new DistanceAggregator(testCase.startColor());
        var distance = aggregator.getTotalDistance(testCase.program());

        assertEquals(testCase.expectedDistance(), distance);
    }
}
