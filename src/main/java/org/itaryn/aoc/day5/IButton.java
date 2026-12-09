package org.itaryn.aoc.day5;

public interface IButton {
    /**
     * Push the button
     *
     * @param current the current displayed current
     * @return the new displayed current after the button is pushed
     */
    int push(int current);
}
