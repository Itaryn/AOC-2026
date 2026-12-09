package org.itaryn.aoc.day5;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;
import java.util.regex.Matcher;

@ApplicationScoped
public class BackspaceButtonFactory extends ButtonFactory implements IButtonFactory {
    public BackspaceButtonFactory() {
        super("^\\[bksp]$");
    }

    @Override
    public Optional<IButton> make(String button) {
        Optional<IButton> result = Optional.empty();
        Matcher matcher = pattern.matcher(button);
        if (matcher.matches()) {
            result = Optional.of(new BackspaceButton());
        }
        return result;
    }
}
