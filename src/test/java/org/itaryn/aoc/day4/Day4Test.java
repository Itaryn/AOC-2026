package org.itaryn.aoc.day4;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day4Test {

    public static Stream<Arguments> provideBarcodesAndInstructions() {
        return Stream.of(
                Arguments.of(new Barcode(new Color[]{Color.RED, Color.GREEN, Color.BLUE, Color.RED, Color.GREEN, Color.BLUE, Color.RED, Color.GREEN, Color.BLUE, Color.RED}), new Color[]{Color.RED, Color.GREEN, Color.BLUE}),
                Arguments.of(new Barcode(new Color[]{Color.UNKNOWN, Color.RED, Color.VIOLET}), new Color[]{Color.VIOLET, Color.RED}),
                Arguments.of(new Barcode(new Color[]{Color.ORANGE, Color.UNKNOWN, Color.UNKNOWN, Color.VIOLET, Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN, Color.YELLOW}), new Color[]{Color.ORANGE, Color.UNKNOWN, Color.YELLOW, Color.VIOLET, Color.UNKNOWN}),
                Arguments.of(new Barcode(new Color[]{Color.UNKNOWN, Color.UNKNOWN, Color.BLUE, Color.GREEN, Color.UNKNOWN, Color.VIOLET, Color.UNKNOWN, Color.UNKNOWN}), new Color[]{Color.UNKNOWN, Color.VIOLET, Color.BLUE, Color.GREEN}),
                Arguments.of(new Barcode(new Color[]{Color.UNKNOWN, Color.UNKNOWN, Color.BLUE, Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN}), new Color[]{Color.BLUE}),
                Arguments.of(new Barcode(new Color[]{Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN}), new Color[]{Color.UNKNOWN})
        );
    }

    @Test
    void getFirstStar_shouldReturn16_ifExample() throws IOException {
        String actual = new Day4(null).getFirstStar("src/test/resources/day4/example.txt");
        assertEquals("16", actual);
    }

    @Test
    void getSecondStar_shouldReturn16_ifExample() throws IOException {
        String actual = new Day4(null).getSecondStar("src/test/resources/day4/example2.txt");
        assertEquals("16", actual);
    }

    @Test
    void readInput_shouldReturnBarcodes_ifExample() throws IOException {
        List<Barcode> expected = List.of(
                new Barcode(new Color[]{Color.RED, Color.GREEN, Color.BLUE, Color.RED, Color.GREEN, Color.BLUE, Color.RED, Color.GREEN, Color.BLUE, Color.RED}),
                new Barcode(new Color[]{Color.UNKNOWN, Color.RED, Color.VIOLET}),
                new Barcode(new Color[]{Color.ORANGE, Color.UNKNOWN, Color.UNKNOWN, Color.VIOLET, Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN, Color.YELLOW}),
                new Barcode(new Color[]{Color.UNKNOWN, Color.UNKNOWN, Color.BLUE, Color.GREEN, Color.UNKNOWN, Color.VIOLET, Color.UNKNOWN, Color.UNKNOWN}),
                new Barcode(new Color[]{Color.UNKNOWN, Color.UNKNOWN, Color.BLUE, Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN}),
                new Barcode(new Color[]{Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN}
                ));
        List<Barcode> actual = new Day4(null).readInput("src/test/resources/day4/example.txt");

        assertEquals(expected, actual);
    }

    @Test
    void getInstructionCount_shouldReturn16_ifExample() {
        List<Barcode> barcodes = List.of(
                new Barcode(new Color[]{Color.RED, Color.GREEN, Color.BLUE, Color.RED, Color.GREEN, Color.BLUE, Color.RED, Color.GREEN, Color.BLUE, Color.RED}),
                new Barcode(new Color[]{Color.UNKNOWN, Color.RED, Color.VIOLET}),
                new Barcode(new Color[]{Color.ORANGE, Color.UNKNOWN, Color.UNKNOWN, Color.VIOLET, Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN, Color.YELLOW}),
                new Barcode(new Color[]{Color.UNKNOWN, Color.UNKNOWN, Color.BLUE, Color.GREEN, Color.UNKNOWN, Color.VIOLET, Color.UNKNOWN, Color.UNKNOWN}),
                new Barcode(new Color[]{Color.UNKNOWN, Color.UNKNOWN, Color.BLUE, Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN}),
                new Barcode(new Color[]{Color.UNKNOWN, Color.UNKNOWN, Color.UNKNOWN}
                ));
        int actual = new Day4(null).getInstructionCount(barcodes);

        assertEquals(16, actual);
    }

    @ParameterizedTest
    @MethodSource("provideBarcodesAndInstructions")
    void getInstruction(Barcode barcode, Color[] expectedInstruction) {
        Color[] actualInstruction = new Day4(null).getInstruction(barcode);
        assertEquals(expectedInstruction.length, actualInstruction.length);
        for (int i = 0; i < expectedInstruction.length; i++) {
            assertEquals(expectedInstruction[i], actualInstruction[i]);
        }
    }
}