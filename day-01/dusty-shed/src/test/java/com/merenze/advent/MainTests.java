package com.merenze.advent;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class MainTests {
    record MostFrequentCase(int amount, List<Integer> input, List<Integer> expected) {};

    static Stream<MostFrequentCase> mostFrequentCases() {
        return Stream.of(
            new MostFrequentCase(3, List.of(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76), List.of(76, 57, 43))
        );
    }

    @ParameterizedTest
    @MethodSource("mostFrequentCases")
    void givenAmountAndArray_whenFindMostFrequent_returnsMostFrequentInAnyOrder(MostFrequentCase testCase) {
        var actual = Main.findMostFrequent(testCase.input(), testCase.amount());
        assertEquals(
            testCase.expected().stream().sorted().toList(),
            actual.stream().sorted().toList());
    }
}
