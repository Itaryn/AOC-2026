package org.itaryn.aoc.day5;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;
import java.util.regex.Matcher;

@ApplicationScoped
public class ReplaceButtonFactory extends ButtonFactory implements IButtonFactory {
    public ReplaceButtonFactory() {
        super("^\\[(\\d)->(\\d)]$");
    }

    @Override
    public Optional<IButton> make(String button) {
        Optional<IButton> result = Optional.empty();
        Matcher matcher = pattern.matcher(button);
        if (matcher.matches()) {
            result = Optional.of(new ReplaceButton(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2))));
        }
        return result;
    }
}
