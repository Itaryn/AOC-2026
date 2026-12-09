package org.itaryn.aoc.day5;

public record AddButton(int value) implements IButton {
    @Override
    public int push(int current) {
        return current * 10 + this.value;
    }
}
