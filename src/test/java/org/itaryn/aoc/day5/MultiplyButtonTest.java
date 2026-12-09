package org.itaryn.aoc.day5;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MultiplyButtonTest {

    @ParameterizedTest
    @CsvSource({
            "1, 8, 8",
            "0, 10, 0",
            "123, 2, 246",
            "123, 3, 369",
    })
    void push_shouldMultiply(int current, int multiplyValue, int expected) {
        MultiplyButton button = new MultiplyButton(multiplyValue);
        assertEquals(expected, button.push(current));
    }
}