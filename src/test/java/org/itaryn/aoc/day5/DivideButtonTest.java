package org.itaryn.aoc.day5;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DivideButtonTest {

    @ParameterizedTest
    @CsvSource({
            "1, 8, 0",
            "5, 2, 2",
            "10, 5, 2",
            "123, 3, 41",
    })
    void push_shouldDivide(int current, int divideValue, int expected) {
        DivideButton button = new DivideButton(divideValue);
        assertEquals(expected, button.push(current));
    }
}