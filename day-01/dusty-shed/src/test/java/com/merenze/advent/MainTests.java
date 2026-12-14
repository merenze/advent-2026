package com.merenze.advent;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class MainTests {
    record MostFrequentCase(int amount, int[] input, int[] expected) {};

    static Stream<MostFrequentCase> mostFrequentCases() {
        return Stream.of(
            new MostFrequentCase(3, new int[] {57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76}, new int[] { 76, 57, 43})
        );
    }

    @ParameterizedTest
    @MethodSource("mostFrequentCases")
    void givenAmountAndArray_whenFindMostFrequent_returnsMostFrequentInAnyOrder(MostFrequentCase testCase) {
        var actual = Main.findMostFrequent(testCase.input(), testCase.amount());
        assertArrayEquals(
            Arrays.stream(testCase.expected()).sorted().toArray(),
            Arrays.stream(actual).sorted().toArray());
    }
}
