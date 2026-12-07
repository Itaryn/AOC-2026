package org.itaryn.aoc.day4;

public enum Color {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v'),
    UNKNOWN('?');

    private final char code;

    Color(char code) {
        this.code = code;
    }

    public static Color fromCode(char code) {
        for (Color waypoint : Color.values()) {
            if (waypoint.code == code) {
                return waypoint;
            }
        }
        throw new IllegalArgumentException("Invalid code: " + code);
    }
}
