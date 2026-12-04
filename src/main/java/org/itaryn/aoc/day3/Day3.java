package org.itaryn.aoc.day3;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.itaryn.aoc.ExerciseHelper;
import org.itaryn.aoc.IExercise;
import picocli.CommandLine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@ApplicationScoped
@CommandLine.Command(name = "day3", description = "Run Day 3 Exercise")
public class Day3 implements IExercise, Runnable {
    private final ExerciseHelper exerciseHelper;

    @Inject
    public Day3(ExerciseHelper exerciseHelper) {
        this.exerciseHelper = exerciseHelper;
    }

    @Override
    public int getDay() {
        return 3;
    }

    @Override
    public String getFirstStar(String input) throws IOException {
        return String.valueOf(getAllStrictSquares(readInput(input)));
    }

    @Override
    public String getSecondStar(String input) throws IOException {
        return String.valueOf(getAllSquares(readInput(input)));
    }

    @Override
    public void run() {
        exerciseHelper.runExercise(this);
    }

    protected Forest readInput(String filePath) throws IOException {
        Plot[][] plots = Files.readAllLines(Path.of(filePath)).stream()
                .map(line -> line.chars()
                        .mapToObj(c -> c == '#' ? Plot.TREE : Plot.EMPTY)
                        .toArray(Plot[]::new))
                .toArray(Plot[][]::new);
        return new Forest(plots);
    }

    protected int getAllStrictSquares(Forest forest) {
        int totalSquares = 0;
        for (int y = 0; y < forest.plots().length - 1; y++) {
            for (int x = 0; x < forest.plots()[0].length - 1; x++) {
                totalSquares += getSquares(forest, x, y);
            }
        }
        return totalSquares;
    }

    protected int getAllSquares(Forest forest) {
        int totalSquares = 0;
        for (int y = 0; y < forest.plots().length - 1; y++) {
            for (int x = 0; x < forest.plots()[0].length - 1; x++) {
                totalSquares += getSquares(forest, x, y) + getRotatedSquares(forest, x, y);
            }
        }
        return totalSquares;
    }

    protected int getSquares(Forest forest, int x, int y) {
        int squares = 0;

        if (isTree(forest, x, y)) {
            for (int i = 1; i < forest.plots().length - y && i < forest.plots()[0].length - x; i++) {
                if (isSquare(forest, x, y, i)) {
                    squares++;
                }
            }
        }

        return squares;
    }

    protected int getRotatedSquares(Forest forest, int x, int y) {
        int squares = 0;

        if (isTree(forest, x, y)) {
            for (int xDistance = 1; xDistance < forest.plots()[0].length - x; xDistance++) {
                for (int yDistance = 1; yDistance < forest.plots().length - y; yDistance++) {
                    if (isRotatedSquare(forest, x, y, xDistance, yDistance)) {
                        squares++;
                    }
                }
            }
        }

        return squares;
    }

    private boolean isTree(Forest forest, int x, int y) {
        return x >= 0 && x < forest.plots()[0].length &&
                y >= 0 && y < forest.plots().length &&
                forest.plots()[y][x] == Plot.TREE;
    }

    private boolean isSquare(Forest forest, int x, int y, int i) {
        return isTree(forest, x, y) &&
                isTree(forest, x + i, y) &&
                isTree(forest, x + i, y + i) &&
                isTree(forest, x, y + i);
    }

    private boolean isRotatedSquare(Forest forest, int x, int y, int xDistance, int yDistance) {
        return isTree(forest, x, y) &&
                isTree(forest, x + xDistance, y + yDistance) &&
                isTree(forest, x + xDistance - yDistance, y + xDistance + yDistance) &&
                isTree(forest, x - yDistance, y + xDistance);
    }
}
