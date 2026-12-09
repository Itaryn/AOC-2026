package org.itaryn.aoc.day5;

public record ReplaceButton(int before, int after) implements IButton {
    @Override
    public int push(int current) {
        return Integer.parseInt(Integer.toString(current).replaceAll(Integer.toString(before), Integer.toString(after)));
    }
}
