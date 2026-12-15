package com.merenze.advent;

import static com.merenze.advent.Color.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ProgramRearrangerTests {
    record RearrangeCase(List<Color> program, List<Color> expectedRearranged) {}

    static Stream<RearrangeCase> rearrangeCases() {
        return Stream.of(
            new RearrangeCase(List.of(VIOLET, RED, VIOLET, BLUE, VIOLET, GREEN), List.of(RED, VIOLET, VIOLET, VIOLET, BLUE, GREEN)),
            new RearrangeCase(
                List.of(GREEN, RED, ORANGE, ORANGE, VIOLET, YELLOW, YELLOW, ORANGE, YELLOW, ORANGE),
                List.of(RED, VIOLET, GREEN, YELLOW, YELLOW, YELLOW, ORANGE, ORANGE, ORANGE, ORANGE)
            ),
            new RearrangeCase(
                List.of(RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET, RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET, RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET),
                List.of(RED, RED, RED, VIOLET, VIOLET, VIOLET, BLUE, BLUE, BLUE, GREEN, GREEN, GREEN, YELLOW, YELLOW, YELLOW, ORANGE, ORANGE, ORANGE)
            )
        );
    }

    @ParameterizedTest
    @MethodSource("rearrangeCases")
    void givenProgram_whenRearranged_producesExpectedProgram(RearrangeCase testCase) {
        var rearranger = new ProgramRearranger(RED);
        var rearranged = rearranger.getRearranged(testCase.program());
        
        assertEquals(testCase.expectedRearranged(), rearranged);
    }
}
