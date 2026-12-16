package com.merenze.advent;

import static com.merenze.advent.TestUtils.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.FieldSource;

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

        assertForestIsSize(forest, width, height);
    }

    static List<List<Location>> setTreeCases = List.of(
        List.of(),
        List.of(new Location(0, 0)),
        List.of(new Location(1, 2), new Location(2, 1)),
        List.of(new Location(0, 0), new Location(0, 1), new Location(0, 2)),
        List.of(new Location(0, 0), new Location(1, 0), new Location(2, 0)),
        List.of(new Location(0, 0), new Location(1, 1), new Location(2, 2)),
        List.of(new Location(0, 2), new Location(2, 0), new Location(3, 4), new Location(4, 1))
    );

    @ParameterizedTest
    @FieldSource("setTreeCases")
    void givenTreeLocations_whenBuild_thenReturnsSelf_andForestHasTreesInExpectedLocations(List<Location> locations) {
        var width = locations.stream().map(Location::col).max(Integer::compare).orElse(0) + 1;
        var height = locations.stream().map(Location::row).max(Integer::compare).orElse(0) + 1;

        var builder = new Forest.Builder(width, height);

        for (var location : locations) {
            var result = builder.setTree(location.row(), location.col());
            assertSame(builder, result);
        }

        var forest = builder.build();

        TestUtils.assertForestHasTreesInExactlyLocations(forest, locations);
    }

    @Test
    void whenSetTree_ifAlreadyBuilt_builtTreeIsNotAffected() {
        var builder = new Forest.Builder(1, 1);
        var forest = builder.build();

        builder.setTree(0, 0);
        assertFalse(forest.isTree(0, 0));
    }
}
