package org.itaryn.aoc.day2;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.itaryn.aoc.ExerciseHelper;
import org.itaryn.aoc.IExercise;
import picocli.CommandLine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;

@ApplicationScoped
@CommandLine.Command(name = "day2", description = "Run Day 2 Exercise")
public class Day2 implements IExercise, Runnable {
    private final ExerciseHelper exerciseHelper;

    @Inject
    public Day2(ExerciseHelper exerciseHelper) {
        this.exerciseHelper = exerciseHelper;
    }

    @Override
    public int getDay() {
        return 2;
    }

    @Override
    public String getFirstStar(String input) throws IOException {
        return String.valueOf(getTotalDistance(readInput(input)));
    }

    @Override
    public String getSecondStar(String input) throws IOException {
        return String.valueOf(getMaxDistance(readInput(input)));
    }

    @Override
    public void run() {
        exerciseHelper.runExercise(this);
    }

    protected List<Waypoint> readInput(String filePath) throws IOException {
        return Files.readString(Path.of(filePath)).chars().mapToObj(c -> (char) c).map(Waypoint::fromCode).toList();
    }

    protected int getTotalDistance(List<Waypoint> waypoints) {
        int totalDistance = getDistance(Waypoint.first(), waypoints.getFirst());
        for (int i = 0; i < waypoints.size() - 1; i++) {
            totalDistance += getDistance(waypoints.get(i), waypoints.get(i + 1));
        }
        return totalDistance;
    }

    protected int getDistance(Waypoint start, Waypoint end) {
        int loop = Waypoint.values().length;
        return Math.floorMod(end.position() - start.position() - 1, loop) + 1;
    }

    protected int getMaxDistance(List<Waypoint> waypoints) {
        EnumMap<Waypoint, Integer> count = new EnumMap<>(Waypoint.class);
        for (Waypoint waypoint : waypoints) {
            count.compute(waypoint, (k, v) -> v == null ? 1 : v + 1);
        }
        int loop = Waypoint.values().length;
        Waypoint first = Waypoint.first();
        int total = count.getOrDefault(first, 0) * loop;
        Waypoint previous = first;

        for (Waypoint waypoint : Arrays.stream(Waypoint.values())
                .filter(w -> w != first)
                .sorted(Comparator.comparingInt(Waypoint::position).reversed())
                .toList()) {
            int occurrences = count.getOrDefault(waypoint, 0);
            if (occurrences > 0) {
                total += (occurrences - 1) * loop + getDistance(previous, waypoint);
                previous = waypoint;
            }
        }
        return total;
    }
}
