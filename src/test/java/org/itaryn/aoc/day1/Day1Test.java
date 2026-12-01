package org.itaryn.aoc.day1;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day1Test {
    @Test
    void getFirstStar_shouldReturnExampleResult() throws IOException {
        String actual = new Day1(null).getFirstStar("src/test/resources/day1/example.txt");
        assertEquals("186276", actual);
    }

    @Test
    void getSecondStar_shouldReturnExampleResult() throws IOException {
        String actual = new Day1(null).getSecondStar("src/test/resources/day1/example.txt");
        assertEquals("193050", actual);
    }

    @Test
    void readInput_shouldReturnList() throws IOException {
        List<ContainerId> expected = List.of(new ContainerId(57),
                new ContainerId(57),
                new ContainerId(55),
                new ContainerId(57),
                new ContainerId(76),
                new ContainerId(78),
                new ContainerId(57),
                new ContainerId(45),
                new ContainerId(43),
                new ContainerId(78),
                new ContainerId(43),
                new ContainerId(76),
                new ContainerId(43),
                new ContainerId(78),
                new ContainerId(57),
                new ContainerId(45),
                new ContainerId(57),
                new ContainerId(76),
                new ContainerId(43),
                new ContainerId(43),
                new ContainerId(76));
        List<ContainerId> actual = new Day1(null).readInput("src/test/resources/day1/example.txt");

        assertEquals(expected, actual);
    }

    @Test
    void getMost_shouldReturnTheMostCommon_ifLimitedToOne() {
        List<ContainerId> ids = List.of(new ContainerId(57),
                new ContainerId(57),
                new ContainerId(55),
                new ContainerId(57),
                new ContainerId(76),
                new ContainerId(78),
                new ContainerId(57),
                new ContainerId(45),
                new ContainerId(43),
                new ContainerId(78),
                new ContainerId(43),
                new ContainerId(76),
                new ContainerId(43),
                new ContainerId(78),
                new ContainerId(57),
                new ContainerId(45),
                new ContainerId(57),
                new ContainerId(76),
                new ContainerId(43),
                new ContainerId(43),
                new ContainerId(76));
        List<ContainerId> actual = new Day1(null).getMost(ids, 1);
        assertEquals(List.of(new ContainerId(57)), actual);
    }

    @Test
    void getMost_shouldReturnTheThreeMostCommon_ifLimitedToThree() {
        List<ContainerId> ids = List.of(new ContainerId(57),
                new ContainerId(57),
                new ContainerId(55),
                new ContainerId(57),
                new ContainerId(76),
                new ContainerId(78),
                new ContainerId(57),
                new ContainerId(45),
                new ContainerId(43),
                new ContainerId(78),
                new ContainerId(43),
                new ContainerId(76),
                new ContainerId(43),
                new ContainerId(78),
                new ContainerId(57),
                new ContainerId(45),
                new ContainerId(57),
                new ContainerId(76),
                new ContainerId(43),
                new ContainerId(43),
                new ContainerId(76));
        List<ContainerId> actual = new Day1(null).getMost(ids, 3);
        assertEquals(List.of(new ContainerId(57), new ContainerId(43), new ContainerId(76)), actual);
    }

    @Test
    void getLeast_shouldReturnTheThreeLeastCommon_ifLimitedToThree() {
        List<ContainerId> ids = List.of(new ContainerId(57),
                new ContainerId(57),
                new ContainerId(55),
                new ContainerId(57),
                new ContainerId(76),
                new ContainerId(78),
                new ContainerId(57),
                new ContainerId(45),
                new ContainerId(43),
                new ContainerId(78),
                new ContainerId(43),
                new ContainerId(76),
                new ContainerId(43),
                new ContainerId(78),
                new ContainerId(57),
                new ContainerId(45),
                new ContainerId(57),
                new ContainerId(76),
                new ContainerId(43),
                new ContainerId(43),
                new ContainerId(76));

        List<ContainerId> actual = new Day1(null).getLeast(ids, 3);

        assertEquals(List.of(new ContainerId(55), new ContainerId(45), new ContainerId(78)), actual);
    }
}