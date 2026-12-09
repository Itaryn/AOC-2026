package org.itaryn.aoc.day5;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReplaceButtonTest {
    @ParameterizedTest
    @CsvSource({
            "123, 4, 0, 123"
    })
    void push_shouldReplaceDigits(int current, int before, int after, int expected) {
        ReplaceButton button = new ReplaceButton(before, after);
        assertEquals(expected, button.push(current));
    }

    @ParameterizedTest
    @CsvSource({
            "123, 4, 0, 123",
            "123, 0, 6, 123",
            "123, 5, 2, 123"
    })
    void push_shouldNotReplaceDigits_ifNoMatching(int current, int before, int after, int expected) {
        ReplaceButton button = new ReplaceButton(before, after);
        assertEquals(expected, button.push(current));
    }
}