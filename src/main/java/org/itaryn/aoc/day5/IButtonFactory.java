package org.itaryn.aoc.day5;

import java.util.Optional;

public interface IButtonFactory {
    /**
     * Make a button from the given string
     *
     * @param button the string to make the button from
     * @return the button made from the string
     */
    Optional<IButton> make(String button);
}
