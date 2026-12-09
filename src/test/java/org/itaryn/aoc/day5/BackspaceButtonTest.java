package org.itaryn.aoc.day5;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BackspaceButtonTest {

    @ParameterizedTest
    @CsvSource({
            "123, 12",
            "8, 0",
            "1234, 123",
    })
    void push_shouldRemoveTheRighestNumber(int input, int expected) {
        assertEquals(expected, new BackspaceButton().push(input));
    }
}