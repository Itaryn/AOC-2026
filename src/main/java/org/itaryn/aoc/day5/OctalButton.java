package org.itaryn.aoc.day5;

public record OctalButton() implements IButton {
    @Override
    public int push(int current) {
        return Integer.parseInt(Integer.toOctalString(current));
    }
}
