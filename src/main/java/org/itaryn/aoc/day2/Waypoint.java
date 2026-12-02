package org.itaryn.aoc.day2;

import java.util.Arrays;

public enum Waypoint {
    RED('r', 0),
    ORANGE('o', 1),
    YELLOW('y', 2),
    GREEN('g', 3),
    BLUE('b', 4),
    VIOLET('v', 5);

    private final char code;
    private final int position;

    Waypoint(char code, int position) {
        this.code = code;
        this.position = position;
    }

    public static Waypoint fromCode(char code) {
        for (Waypoint waypoint : Waypoint.values()) {
            if (waypoint.code == code) {
                return waypoint;
            }
        }
        throw new IllegalArgumentException("Invalid code: " + code);
    }

    public static Waypoint first() {
        return Arrays.stream(Waypoint.values()).filter(waypoint -> waypoint.position == 0).findFirst().orElseThrow();
    }

    public int position() {
        return position;
    }
}
