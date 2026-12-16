package com.merenze.advent;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.FieldSource;

public class SquareCounterTests {
    record CountCase(Forest forest, int expectedAmount) {}

    static List<CountCase> countCases = List.of(
        new CountCase(new Forest.Builder(5, 5)
            .setTree(0, 0)
            .setTree(4, 4)
            .setTree(0, 4)
            .setTree(4, 0)
            .setTree(4, 4)
            .build(), 1),

        new CountCase(new Forest.Builder(5, 5)
            .setTree(0, 1)
            .setTree(0, 4)
            .setTree(3, 1)
            .setTree(3, 4)
            .build(), 1),

        new CountCase(new Forest.Builder(5, 5)
            .setTree(2, 1)
            .setTree(2, 2)
            .setTree(3, 1)
            .setTree(3, 2)
            .build(), 1),

        new CountCase(new Forest.Builder(5, 5)
            .setTree(0, 0)
            .setTree(0, 2)
            .setTree(0, 3)
            .setTree(0, 4)
            .setTree(1, 1)
            .setTree(1, 2)
            .setTree(1, 4)
            .setTree(2, 0)
            .setTree(2, 1)
            .setTree(2, 3)
            .setTree(2, 4)
            .setTree(3, 1)
            .setTree(3, 3)
            .setTree(4, 1)
            .setTree(4, 2)
            .setTree(4, 4)
            .build(), 1),

        new CountCase(new Forest.Builder(4, 4)
            .setTree(0, 0)
            .setTree(0, 3)
            .setTree(1, 1)
            .setTree(1, 2)
            .setTree(2, 1)
            .setTree(2, 2)
            .setTree(3, 0)
            .setTree(3, 3)
            .build(), 2),

        new CountCase(new Forest.Builder(5, 5)
            .setTree(0, 0)
            .setTree(0, 4)
            .setTree(2, 2)
            .setTree(2, 4)
            .setTree(4,0)
            .setTree(4,2)
            .setTree(4, 4)
            .build(), 2),

        new CountCase(new Forest.Builder(7, 7)
            .setTree(0, 0)
            .setTree(0, 4)
            .setTree(2, 2)
            .setTree(2, 6)
            .setTree(4, 0)
            .setTree(4, 4)
            .setTree(6, 2)
            .setTree(6, 6)
            .build(), 2),

        new CountCase(new Forest.Builder(5, 5)
            .setTree(0, 1)
            .setTree(0, 2)
            .setTree(1, 1)
            .setTree(1, 2)
            .setTree(1, 4)
            .setTree(3, 0)
            .setTree(3, 2)
            .setTree(3, 3)
            .setTree(4, 2)
            .setTree(4, 3)
            .build(), 2),

        new CountCase(new Forest.Builder(5, 5)
            .setTree(0, 0)
            .setTree(0, 2)
            .setTree(0, 4)
            .setTree(2, 0)
            .setTree(2, 2)
            .setTree(2, 4)
            .setTree(4, 0)
            .setTree(4, 2)
            .setTree(4, 4)
            .build(), 5),

        new CountCase(new Forest.Builder(5, 5)
            .setTree(0, 0)
            .setTree(0, 1)
            .setTree(0, 2)
            .setTree(0, 3)
            .setTree(0, 4)
            .setTree(1, 0)
            .setTree(1, 1)
            .setTree(1, 2)
            .setTree(1, 3)
            .setTree(1, 4)
            .setTree(2, 0)
            .setTree(2, 1)
            .setTree(2, 2)
            .setTree(2, 3)
            .setTree(2, 4)
            .setTree(3, 0)
            .setTree(3, 1)
            .setTree(3, 2)
            .setTree(3, 3)
            .setTree(3, 4)
            .setTree(4, 0)
            .setTree(4, 1)
            .setTree(4, 2)
            .setTree(4, 3)
            .setTree(4, 4)
            .build(), 30)
    );

    @ParameterizedTest
    @FieldSource("countCases")
    void givenForest_whenCountSquares_returnsExpectedAmount(CountCase testCase) {
        var counter = new SquareCounter();
        var amount = counter.countSquares(testCase.forest());
        
        assertEquals(testCase.expectedAmount(), amount);
    }

    static List<CountCase> countWithRotationsCases = List.of(
        new CountCase(new Forest.Builder(7, 7)
            .setTree(0, 0)
            .setTree(0, 3)
            .setTree(0, 6)
            .setTree(3, 0)
            .setTree(3, 3)
            .setTree(3, 6)
            .setTree(6, 0)
            .setTree(6, 3)
            .setTree(6, 6)
            .build(), 6),

        new CountCase(new Forest.Builder(7, 7)
            .setTree(0, 2)
            .setTree(1, 4)
            .setTree(2, 1)
            .setTree(2, 6)
            .setTree(3, 3)
            .setTree(4, 0)
            .setTree(4, 5)
            .setTree(5, 2)
            .setTree(6, 5)
            .build(), 6),

        new CountCase(new Forest.Builder(5, 5)
            .setTree(0, 0)
            .setTree(0, 2)
            .setTree(0, 3)
            .setTree(0, 4)
            .setTree(1, 1)
            .setTree(1, 2)
            .setTree(1, 4)
            .setTree(2, 0)
            .setTree(2, 1)
            .setTree(2, 4)
            .setTree(2, 5)
            .setTree(3, 1)
            .setTree(3, 3)
            .setTree(4, 1)
            .setTree(4, 2)
            .setTree(4, 4)
            .build(), 5),

        new CountCase(new Forest.Builder(7, 7)
            .setTree(0, 0)
            .setTree(0, 1)
            .setTree(0, 2)
            .setTree(0, 3)
            .setTree(0, 4)
            .setTree(0, 5)
            .setTree(0, 6)
            .setTree(1, 0)
            .setTree(1, 1)
            .setTree(1, 2)
            .setTree(1, 3)
            .setTree(1, 4)
            .setTree(1, 5)
            .setTree(1, 6)
            .setTree(2, 0)
            .setTree(2, 1)
            .setTree(2, 2)
            .setTree(2, 3)
            .setTree(2, 4)
            .setTree(2, 5)
            .setTree(2, 6)
            .setTree(3, 0)
            .setTree(3, 1)
            .setTree(3, 2)
            .setTree(3, 3)
            .setTree(3, 4)
            .setTree(3, 5)
            .setTree(3, 6)
            .setTree(4, 0)
            .setTree(4, 1)
            .setTree(4, 2)
            .setTree(4, 3)
            .setTree(4, 4)
            .setTree(4, 5)
            .setTree(4, 6)
            .build(), 196)
    );

    void givenForest_whenCountSquaresWithRotations_returnsExpectedAmount(CountCase testCase) {
        var counter = new SquareCounter(true);
        var amount = counter.countSquares(testCase.forest());

        assertEquals(testCase.expectedAmount(), amount);
    }
}
