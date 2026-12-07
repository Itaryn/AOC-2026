package org.itaryn.aoc.day4;

import java.util.Arrays;
import java.util.Objects;

public record Barcode(Color[] colors) {
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Barcode barcode = (Barcode) o;
        return Objects.deepEquals(colors, barcode.colors);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(colors);
    }
}
