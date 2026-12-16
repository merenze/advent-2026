package com.merenze.advent;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.FieldSource;

import com.merenze.advent.TestUtils.CountCase;

public class RotatedSquareCounterTests {
    static List<CountCase> countCases = List.of(
        new CountCase(new Forest.Builder(5, 5)
            .setTree(0, 1)
            .setTree(1, 4)
            .setTree(3, 0)
            .setTree(4, 3)
            .build(), 1),

        new CountCase(new Forest.Builder(5, 5)
            .setTree(0, 2)
            .setTree(2, 0)
            .setTree(2, 4)
            .setTree(4, 2)
            .build(), 1),

        new CountCase(new Forest.Builder(7, 7)
            .setTree(0, 4)
            .setTree(2, 0)
            .setTree(4, 6)
            .setTree(6, 2)
            .build(), 1),
        
        new CountCase(new Forest.Builder(7, 7)
            .setTree(0,0)
            .setTree(0, 3)
            .setTree(0, 6)
            .setTree(3, 0)
            .setTree(3, 3)
            .setTree(3, 6)
            .setTree(6, 0)
            .setTree(6, 3)
            .setTree(6, 6)
            .build(), 1),

        new CountCase(new Forest.Builder(7, 7)
                .setTree(0, 2)
                .setTree(1, 4)
                .setTree(2, 1)
                .setTree(2, 6)
                .setTree(3, 3)
                .setTree(4, 0)
                .setTree(4, 5)
                .setTree(5, 2)
                .setTree(6, 4)
                .build(), 6)
        );

    @ParameterizedTest
    @FieldSource("countCases")
    void givenTree_whenCountSquares_thenReturnsRotatedSquareCount(CountCase testCase) {
        var counter = new RotatedSquareCounter();
        var count = counter.countSquares(testCase.forest());

        assertEquals(testCase.expectedAmount(), count);
    }
}
