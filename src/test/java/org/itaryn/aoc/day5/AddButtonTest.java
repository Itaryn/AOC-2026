package org.itaryn.aoc.day5;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AddButtonTest {

    @ParameterizedTest
    @CsvSource({
            "1, 8, 18",
            "5, 2, 52",
            "10, 5, 105",
            "123, 3, 1233",
            "0, 3, 3",
    })
    void push_shouldAddNumberToTheRight(int current, int addValue, int expected) {
        AddButton button = new AddButton(addValue);
        assertEquals(expected, button.push(current));
    }
}