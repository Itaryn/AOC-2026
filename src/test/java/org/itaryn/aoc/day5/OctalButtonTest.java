package org.itaryn.aoc.day5;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OctalButtonTest {

    @ParameterizedTest
    @CsvSource({
            "123, 173",
            "8, 10",
            "4, 4",
            "0, 0",
    })
    void push_shouldTransformToBase8(int input, int expected) {
        assertEquals(expected, new OctalButton().push(input));
    }
}