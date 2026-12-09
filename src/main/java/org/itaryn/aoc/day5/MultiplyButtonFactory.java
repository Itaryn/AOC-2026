package org.itaryn.aoc.day5;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;
import java.util.regex.Matcher;

@ApplicationScoped
public class MultiplyButtonFactory extends ButtonFactory implements IButtonFactory {
    public MultiplyButtonFactory() {
        super("^\\[\\*(\\d)]$");
    }

    @Override
    public Optional<IButton> make(String button) {
        Optional<IButton> result = Optional.empty();
        Matcher matcher = pattern.matcher(button);
        if (matcher.matches()) {
            result = Optional.of(new MultiplyButton(Integer.parseInt(matcher.group(1))));
        }
        return result;
    }
}
