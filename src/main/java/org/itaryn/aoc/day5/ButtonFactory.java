package org.itaryn.aoc.day5;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class ButtonFactory {
    protected final Pattern pattern;

    protected ButtonFactory(String pattern) {
        this.pattern = Pattern.compile(pattern);
    }

    public Matcher makeMatcher(String button) {
        return pattern.matcher(button);
    }
}
