package com.merenze.advent;

import static com.merenze.advent.Color.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class ProgramParserTests {
    record ParseCase(String programString, List<Color> expectedProgram) {}

    static Stream<ParseCase> parseCases() {
        return Stream.of(
            new ParseCase("roygbv", List.of(RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET)),
            new ParseCase("vbgyor", List.of(VIOLET, BLUE, GREEN, YELLOW, ORANGE, RED)),
            new ParseCase("vrvbrybvb", List.of(VIOLET, RED, VIOLET, BLUE, RED, YELLOW, BLUE, VIOLET, BLUE))
        );
    }

    @ParameterizedTest
    @MethodSource("parseCases")
    void givenProgramString_whenParse_thenReturnsExpectedProgram(ParseCase testCase) {
        var parser = new ProgramParser();
        var program = parser.parse(testCase.programString());
        
        assertEquals(testCase.expectedProgram(), program);
    }
}
