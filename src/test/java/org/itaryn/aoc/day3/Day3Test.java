package org.itaryn.aoc.day3;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day3Test {

    @Test
    void getFirstStar_shouldReturn2_ifExample() throws IOException {
        String actual = new Day3(null).getFirstStar("src/test/resources/day3/example.txt");
        assertEquals("2", actual);
    }

    @Test
    void readInput_shouldReturnForest_ifExample() throws IOException {
        Forest expected = new Forest(new Plot[][]{
                {Plot.EMPTY, Plot.TREE, Plot.TREE, Plot.EMPTY, Plot.EMPTY},
                {Plot.EMPTY, Plot.TREE, Plot.TREE, Plot.EMPTY, Plot.TREE},
                {Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY},
                {Plot.TREE, Plot.EMPTY, Plot.TREE, Plot.TREE, Plot.EMPTY},
                {Plot.EMPTY, Plot.EMPTY, Plot.TREE, Plot.TREE, Plot.EMPTY}
        });
        Forest actual = new Day3(null).readInput("src/test/resources/day3/example.txt");
        assertEquals(expected, actual);
    }

    @Test
    void getAllStrictSquares_shouldReturn5_ifTreeAndEmptyPlots() {
        Forest forest = new Forest(new Plot[][]{
                {Plot.TREE, Plot.EMPTY, Plot.TREE, Plot.EMPTY, Plot.TREE},
                {Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY},
                {Plot.TREE, Plot.EMPTY, Plot.TREE, Plot.EMPTY, Plot.TREE},
                {Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY},
                {Plot.TREE, Plot.EMPTY, Plot.TREE, Plot.EMPTY, Plot.TREE}
        });
        int actual = new Day3(null).getAllStrictSquares(forest);
        assertEquals(5, actual);
    }

    @Test
    void getAllStrictSquares_shouldReturn2_ifTreeWithNoSquare() {
        Forest forest = new Forest(new Plot[][]{
                {Plot.EMPTY, Plot.TREE, Plot.TREE, Plot.EMPTY, Plot.EMPTY},
                {Plot.EMPTY, Plot.TREE, Plot.TREE, Plot.EMPTY, Plot.TREE},
                {Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY},
                {Plot.TREE, Plot.EMPTY, Plot.TREE, Plot.TREE, Plot.EMPTY},
                {Plot.EMPTY, Plot.EMPTY, Plot.TREE, Plot.TREE, Plot.EMPTY}
        });
        int actual = new Day3(null).getAllStrictSquares(forest);
        assertEquals(2, actual);
    }

    @Test
    void getAllStrictSquares_shouldReturn30_ifOnlyTrees() {
        Forest forest = new Forest(new Plot[][]{
                {Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE},
                {Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE},
                {Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE},
                {Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE},
                {Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE}
        });
        int actual = new Day3(null).getAllStrictSquares(forest);
        assertEquals(30, actual);
    }

    @Test
    void getAllSquares_shouldReturn196_ifOnlyTrees() {
        Forest forest = new Forest(new Plot[][]{
                {Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE},
                {Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE},
                {Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE},
                {Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE},
                {Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE},
                {Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE},
                {Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE}
        });
        int actual = new Day3(null).getAllSquares(forest);
        assertEquals(196, actual);
    }

    @Test
    void getSquares_shouldReturn1_ifOneSquare() {
        Forest forest = new Forest(new Plot[][]{
                {Plot.TREE, Plot.TREE, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY},
                {Plot.TREE, Plot.TREE, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY},
                {Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY},
                {Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY},
                {Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY}
        });
        int actual = new Day3(null).getSquares(forest, 0, 0);
        assertEquals(1, actual);
    }

    @Test
    void getSquares_shouldReturn4_ifFourSquare() {
        Forest forest = new Forest(new Plot[][]{
                {Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE, Plot.TREE},
                {Plot.TREE, Plot.TREE, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY},
                {Plot.TREE, Plot.EMPTY, Plot.TREE, Plot.EMPTY, Plot.EMPTY},
                {Plot.TREE, Plot.EMPTY, Plot.EMPTY, Plot.TREE, Plot.EMPTY},
                {Plot.TREE, Plot.EMPTY, Plot.EMPTY, Plot.EMPTY, Plot.TREE}
        });
        int actual = new Day3(null).getSquares(forest, 0, 0);
        assertEquals(4, actual);
    }
}