package com.merenze.advent;

import static com.merenze.advent.TestUtils.*;

import java.util.List;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.FieldSource;

import com.merenze.advent.TestUtils.Location;

public class ForestParserTests {
    record ParseCase(String input, int expectedWidth, int expectedHeight, List<Location> expectedTreeLocations) {};

    static List<ParseCase> parseCases = List.of(
        new ParseCase("""
            #...#
            .....
            .....
            .....
            #...#
            """, 5, 5, List.of(
                new Location(0, 0),
                new Location(0, 4),
                new Location(4, 0),
                new Location(4, 4)
            )
        ),

        new ParseCase("""
            .#..#
            .....
            .....
            .#..#
            .....
            """, 5, 5, List.of(
                new Location(0, 1),
                new Location(0, 4),
                new Location(3, 1),
                new Location(3, 4)
            )
        
        )
    );

    @ParameterizedTest
    @FieldSource("parseCases")
    void givenInput_whenParse_returnsExpectedTree(ParseCase testCase) {
        var parser = new ForestParser();
        var forest = parser.parse(testCase.input());

        assertForestIsSize(forest, testCase.expectedWidth(), testCase.expectedHeight());
        assertForestHasTreesInExactlyLocations(forest, testCase.expectedTreeLocations());
    }
}
