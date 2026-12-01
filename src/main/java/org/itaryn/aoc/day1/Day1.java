package org.itaryn.aoc.day1;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.itaryn.aoc.ExerciseHelper;
import org.itaryn.aoc.IExercise;
import picocli.CommandLine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
@CommandLine.Command(name = "day1", description = "Run Day 1 Exercise")
public class Day1 implements IExercise, Runnable {
    private final ExerciseHelper exerciseHelper;

    @Inject
    public Day1(ExerciseHelper exerciseHelper) {
        this.exerciseHelper = exerciseHelper;
    }

    @Override
    public int getDay() {
        return 1;
    }

    @Override
    public String getFirstStar(String input) throws IOException {
        List<ContainerId> ids = readInput(input);
        return getMost(ids, 3)
                .stream()
                .map(ContainerId::id)
                .reduce((a, b) -> a * b)
                .map(Object::toString)
                .orElse("");
    }

    @Override
    public String getSecondStar(String input) throws IOException {
        List<ContainerId> ids = readInput(input);
        return getLeast(ids, 3)
                .stream()
                .map(ContainerId::id)
                .reduce((a, b) -> a * b)
                .map(Object::toString)
                .orElse("");
    }

    @Override
    public void run() {
        exerciseHelper.runExercise(this);
    }

    protected List<ContainerId> readInput(String filePath) throws IOException {
        return Files.readAllLines(Path.of(filePath)).stream().map(line ->
                new ContainerId(Integer.parseInt(line))
        ).toList();
    }

    protected List<ContainerId> getMost(List<ContainerId> ids, int limit) {
        return getByFrequency(ids, limit, Comparator.reverseOrder());
    }

    protected List<ContainerId> getLeast(List<ContainerId> ids, int limit) {
        return getByFrequency(ids, limit, Comparator.naturalOrder());
    }

    private List<ContainerId> getByFrequency(List<ContainerId> ids, int limit, Comparator<Integer> frequencyOrder) {
        Map<ContainerId, Integer> countMap = new HashMap<>();
        for (ContainerId id : ids) {
            countMap.compute(id, (key, value) -> value == null ? 1 : value + 1);
        }
        return countMap.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(frequencyOrder))
                .limit(limit)
                .map(Map.Entry::getKey)
                .toList();
    }
}
