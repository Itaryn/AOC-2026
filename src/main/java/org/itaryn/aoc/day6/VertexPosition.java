package org.itaryn.aoc.day6;

public record VertexPosition(int id, int x, int y) {
    @Override
    public String toString() {
        return "%s,%s".formatted(x, y);
    }
}
