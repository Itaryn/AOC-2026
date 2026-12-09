package org.itaryn.aoc.day5;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import org.itaryn.aoc.ExerciseHelper;
import org.itaryn.aoc.IExercise;
import picocli.CommandLine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

@ApplicationScoped
@CommandLine.Command(name = "day5", description = "Run Day 5 Exercise")
public class Day5 implements IExercise, Runnable {
    private final ExerciseHelper exerciseHelper;
    private final Instance<IButtonFactory> factories;

    @Inject
    public Day5(ExerciseHelper exerciseHelper, Instance<IButtonFactory> factories) {
        this.exerciseHelper = exerciseHelper;
        this.factories = factories;
    }

    @Override
    public int getDay() {
        return 5;
    }

    @Override
    public String getFirstStar(String input) throws IOException {
        return String.valueOf(getAllPossibleTimes(readInput(input), 0, 3).stream().mapToInt(Integer::intValue).sum());
    }

    @Override
    public String getSecondStar(String input) throws IOException {
        return String.valueOf(getAllPossibleTimesWithScreenSize(readInput(input), 4).stream().mapToInt(Integer::intValue).sum());
    }

    @Override
    public void run() {
        exerciseHelper.runExercise(this);
    }

    protected List<IButton> readInput(String filePath) throws IOException {
        return Arrays.stream(Files.readString(Path.of(filePath)).split(" "))
                .map(this::makeButton)
                .toList();
    }

    protected IButton makeButton(String button) {
        return factories.stream()
                .map(factory -> factory.make(button))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No factory found for button: " + button));
    }

    protected Set<Integer> getAllPossibleTimes(List<IButton> buttons, int current, int presses) {
        Set<Integer> possibleTimes = new HashSet<>();
        for (IButton button : buttons) {
            int newValue = button.push(current);
            if (presses == 1) {
                possibleTimes.add(newValue);
            } else {
                possibleTimes.addAll(getAllPossibleTimes(buttons, newValue, presses - 1));
            }
        }
        return possibleTimes;
    }

    protected Set<Integer> getAllPossibleTimesWithScreenSize(List<IButton> buttons, int size) {
        Set<Integer> possibleTimes = new HashSet<>();
        Set<Integer> currentCalculations = new HashSet<>();
        currentCalculations.add(0);
        while (!currentCalculations.isEmpty()) {
            Set<Integer> temp = new HashSet<>();
            currentCalculations.forEach(current -> {
                for (IButton button : buttons) {
                    int newValue = button.push(current);
                    if (!possibleTimes.contains(newValue) && String.valueOf(newValue).length() <= size) {
                        temp.add(newValue);
                    }
                }
            });
            possibleTimes.addAll(currentCalculations);
            currentCalculations = temp;
        }
        return possibleTimes;
    }
}
