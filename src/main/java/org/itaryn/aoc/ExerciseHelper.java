package org.itaryn.aoc;

import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;

@ApplicationScoped
public class ExerciseHelper {
    private static final String INPUT = "src/main/resources/day%d/input.txt";

    public void runExercise(IExercise exercise) {
        String input = INPUT.formatted(exercise.getDay());

        try {

            long start = System.nanoTime();
            String firstStar = exercise.getFirstStar(input);
            long firstDuration = System.nanoTime() - start;

            start = System.nanoTime();
            String secondStar = exercise.getSecondStar(input);
            long secondDuration = System.nanoTime() - start;

            Log.infof(
                    "Day %d, first star is '%s' (%.3f ms), second star is '%s' (%.3f ms)",
                    exercise.getDay(),
                    firstStar,
                    firstDuration / 1_000_000.0,
                    secondStar,
                    secondDuration / 1_000_000.0
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
