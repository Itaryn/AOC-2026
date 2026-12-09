package org.itaryn.aoc.day5;

public record BackspaceButton() implements IButton {
    @Override
    public int push(int current) {
        return current / 10;
    }
}
