package org.itaryn.aoc.day4;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.itaryn.aoc.ExerciseHelper;
import org.itaryn.aoc.IExercise;
import picocli.CommandLine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

@ApplicationScoped
@CommandLine.Command(name = "day4", description = "Run Day 4 Exercise")
public class Day4 implements IExercise, Runnable {
    private final ExerciseHelper exerciseHelper;

    @Inject
    public Day4(ExerciseHelper exerciseHelper) {
        this.exerciseHelper = exerciseHelper;
    }

    @Override
    public int getDay() {
        return 4;
    }

    @Override
    public String getFirstStar(String input) throws IOException {
        return String.valueOf(getInstructionCount(readInput(input)));
    }

    @Override
    public String getSecondStar(String input) throws IOException {
        return String.valueOf(getInstruction(readInput2(input)).length);
    }

    @Override
    public void run() {
        exerciseHelper.runExercise(this);
    }

    protected List<Barcode> readInput(String filePath) throws IOException {
        return Files.readAllLines(Path.of(filePath)).stream()
                .map(line -> line.chars()
                        .mapToObj(c -> Color.fromCode((char) c))
                        .toArray(Color[]::new)
                )
                .map(Barcode::new)
                .toList();
    }

    protected Barcode readInput2(String filePath) throws IOException {
        return new Barcode(Files.readAllLines(Path.of(filePath)).stream()
                .flatMap(line -> line.chars()
                        .mapToObj(c -> Color.fromCode((char) c))
                )
                .toArray(Color[]::new));
    }

    protected int getInstructionCount(List<Barcode> barcodes) {
        return barcodes.stream()
                .map(this::getInstruction)
                .mapToInt(instruction -> instruction.length)
                .sum();
    }

    protected Color[] getInstruction(Barcode barcode) {
        int size = 1;
        boolean found = false;
        Color[] instruction = new Color[0];
        while (size <= barcode.colors().length && !found) {
            boolean error = false;
            instruction = new Color[size];
            Arrays.fill(instruction, Color.UNKNOWN);
            for (int i = 0; i < barcode.colors().length; i += size) {
                for (int j = 0; j < size && i + j < barcode.colors().length; j++) {
                    Color current = barcode.colors()[i + j];
                    if (current != Color.UNKNOWN) {
                        if (instruction[j] == Color.UNKNOWN) {
                            instruction[j] = current;
                        } else if (instruction[j] != current) {
                            error = true;
                        }
                    }
                }
            }
            if (!error) {
                found = true;
            } else {
                size++;
            }
        }
        return instruction;
    }
}
