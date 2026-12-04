package org.itaryn.aoc.day3;

import java.util.Arrays;
import java.util.Objects;

public record Forest(Plot[][] plots) {
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Forest forest = (Forest) o;
        return Objects.deepEquals(plots, forest.plots);
    }

    @Override
    public int hashCode() {
        return Arrays.deepHashCode(plots);
    }
}
