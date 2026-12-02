package org.itaryn.aoc.day2;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;

import static org.itaryn.aoc.day2.Waypoint.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Day2Test {

    public static Stream<Arguments> provideInput() {
        return Stream.of(
                Arguments.of("example1.txt", List.of(ORANGE, BLUE, BLUE, VIOLET, BLUE), 16),
                Arguments.of("example2.txt", List.of(RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET), 11),
                Arguments.of("example3.txt", List.of(VIOLET, BLUE, GREEN, YELLOW, ORANGE, RED), 30),
                Arguments.of("example4.txt", List.of(VIOLET, VIOLET, VIOLET, VIOLET, VIOLET, VIOLET), 35)
        );
    }

    public static Stream<Arguments> provideMaxDistances() {
        return Stream.of(
                Arguments.of(List.of(RED, YELLOW, BLUE, RED, YELLOW, BLUE), 32),
                Arguments.of(List.of(VIOLET, RED, VIOLET, BLUE, VIOLET, GREEN), 33),
                Arguments.of(List.of(GREEN, RED, ORANGE, ORANGE, VIOLET, YELLOW, YELLOW, ORANGE, YELLOW, ORANGE), 55),
                Arguments.of(List.of(RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET, RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET, RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET), 103)
        );
    }

    public static Stream<Arguments> provideWaypoints() {
        return Stream.of(
                Arguments.of(RED, ORANGE, 1),
                Arguments.of(RED, YELLOW, 2),
                Arguments.of(RED, GREEN, 3),
                Arguments.of(RED, BLUE, 4),
                Arguments.of(RED, VIOLET, 5),
                Arguments.of(ORANGE, RED, 5),
                Arguments.of(BLUE, GREEN, 5),
                Arguments.of(BLUE, ORANGE, 3),
                Arguments.of(VIOLET, RED, 1),
                Arguments.of(VIOLET, GREEN, 4)
        );
    }

    @ParameterizedTest
    @MethodSource("provideInput")
    void getFirstStar_shouldReturnExamplesResult(String file, List<Waypoint> waypoints, int expected) throws Exception {
        String actual = new Day2(null).getFirstStar("src/test/resources/day2/%s".formatted(file));

        assertEquals(String.valueOf(expected), actual);
    }

    @ParameterizedTest
    @MethodSource("provideInput")
    void readInput(String file, List<Waypoint> expected, int distance) throws IOException {
        List<Waypoint> waypoints = new Day2(null).readInput("src/test/resources/day2/%s".formatted(file));

        assertEquals(expected, waypoints);
    }

    @ParameterizedTest
    @MethodSource("provideInput")
    void getTotalDistance(String file, List<Waypoint> waypoints, int expected) {
        int actual = new Day2(null).getTotalDistance(waypoints);

        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @EnumSource(Waypoint.class)
    void getDistance_shouldReturnWaypointsTotal_ifSameWaypoints(Waypoint waypoint) {
        int actual = new Day2(null).getDistance(waypoint, waypoint);

        assertEquals(Waypoint.values().length, actual);
    }

    @ParameterizedTest
    @MethodSource("provideWaypoints")
    void getDistance_shouldReturnDistance(Waypoint start, Waypoint end, int expected) {
        int actual = new Day2(null).getDistance(start, end);

        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @MethodSource("provideMaxDistances")
    void getDistance_shouldReturnDistance(List<Waypoint> waypoints, int expected) {
        int actual = new Day2(null).getMaxDistance(waypoints);

        assertEquals(expected, actual);
    }
}