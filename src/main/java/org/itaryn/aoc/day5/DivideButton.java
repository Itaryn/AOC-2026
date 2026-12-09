package org.itaryn.aoc.day5;

public record DivideButton(int value) implements IButton {
    @Override
    public int push(int current) {
        return current / this.value;
    }
}
