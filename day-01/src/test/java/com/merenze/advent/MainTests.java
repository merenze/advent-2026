package com.merenze.advent;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class MainTests {
    record FrequencyCase(int amount, List<Integer> input, List<Integer> expected) {};

    static Stream<FrequencyCase> mostFrequentCases() {
        return Stream.of(
            new FrequencyCase(3, List.of(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76), List.of(76, 57, 43))
        );
    }

    @ParameterizedTest
    @MethodSource("mostFrequentCases")
    void givenAmountAndArray_whenFindMostFrequent_returnsMostFrequentInAnyOrder(FrequencyCase testCase) {
        var actual = Main.findMostFrequent(testCase.input(), testCase.amount());
        assertEquals(
            testCase.expected().stream().sorted().toList(),
            actual.stream().sorted().toList());
    }

    static Stream<FrequencyCase> leastFrequentCases() {
        return Stream.of(
            new FrequencyCase(3, List.of(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76), List.of(55, 45, 78))
        );
    }

    @ParameterizedTest
    @MethodSource("leastFrequentCases")
    void givenAmountAndArray_whenFindLeastFrequent_returnsLeastFrequentInAnyOrder(FrequencyCase testCase) {
        var actual = Main.findLeastFrequent(testCase.input(), testCase.amount());
        assertEquals(
            testCase.expected().stream().sorted().toList(),
            actual.stream().sorted().toList());
    }

    record GetItemsCase(String input, List<Integer> expected) {};

    static Stream<GetItemsCase> getItemsCases() {
        return Stream.of(
            new GetItemsCase(
                """
                10
                32
                43
                1093234
                43
                23
                0
                0
                2342
                """,
            List.of(10, 32, 43, 1093234, 43, 23, 0, 0, 2342)
        )
        );
    }

    @ParameterizedTest
    @MethodSource("getItemsCases")
    void givenItemListInputStream_whenGetItems_thenReturnsItems(GetItemsCase testCase) {
        var inputStream = new ByteArrayInputStream(testCase.input().getBytes(StandardCharsets.UTF_8));
        var actual = Main.getItems(inputStream);

        assertEquals(testCase.expected(), actual);
    }

    record MultiplyCase(List<Integer> factors, int expected) {};

    static Stream<MultiplyCase> multiplyCases() {
        return Stream.of(
            new MultiplyCase(List.of(2, 3, 4), 24),
            new MultiplyCase(List.of(3, 7, 15, 9), 2835)
        );
    }

    @ParameterizedTest
    @MethodSource("multiplyCases")
    void givenFactorList_whenMultiply_computesExpectedProduct(MultiplyCase testCase) {
        var actual = Main.multiply(testCase.factors());
        assertEquals(testCase.expected(), actual);
    }
}
