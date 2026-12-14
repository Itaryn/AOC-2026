package org.itaryn.aoc.day6;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.itaryn.aoc.ExerciseHelper;
import org.itaryn.aoc.IExercise;
import org.jgrapht.Graph;
import org.jgrapht.alg.interfaces.ShortestPathAlgorithm;
import org.jgrapht.alg.shortestpath.BFSShortestPath;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;
import picocli.CommandLine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.stream.Stream;

@ApplicationScoped
@CommandLine.Command(name = "day6", description = "Run Day 6 Exercise")
public class Day6 implements IExercise, Runnable {
    private final ExerciseHelper exerciseHelper;

    @Inject
    public Day6(ExerciseHelper exerciseHelper) {
        this.exerciseHelper = exerciseHelper;
    }

    @Override
    public int getDay() {
        return 6;
    }

    @Override
    public String getFirstStar(String input) throws IOException {
        return String.valueOf(getCenter(readInput(input)));
    }

    @Override
    public String getSecondStar(String input) throws IOException {
        return getPosition(
                readInput(input),
                2026,
                new VertexPosition(1, 47, 30),
                new VertexPosition(2, 29, 59),
                new VertexPosition(3, 56, 35))
                .toString();
    }

    @Override
    public void run() {
        exerciseHelper.runExercise(this);
    }

    protected Graph<Integer, DefaultEdge> readInput(String filePath) throws IOException {
        Graph<Integer, DefaultEdge> graph = new SimpleGraph<>(DefaultEdge.class);

        Files.readAllLines(Path.of(filePath)).forEach(line -> {
            String[] parts = line.split("-");

            Integer lightId = Integer.parseInt(parts[0]);
            Integer[] connectedLights = Arrays.stream(parts[1].split(",")).map(Integer::parseInt).toArray(Integer[]::new);

            graph.addVertex(lightId);
            for (Integer connectedLight : connectedLights) {
                graph.addVertex(connectedLight);
                graph.addEdge(lightId, connectedLight);
            }
        });

        return graph;
    }

    protected int getCenter(Graph<Integer, DefaultEdge> graph) {
        BFSShortestPath<Integer, DefaultEdge> shortestPaths = new BFSShortestPath<>(graph);

        int center = -1;
        double minEccentricity = Double.POSITIVE_INFINITY;

        for (Integer source : graph.vertexSet()) {
            ShortestPathAlgorithm.SingleSourcePaths<Integer, DefaultEdge> paths = shortestPaths.getPaths(source);
            double eccentricity = graph.vertexSet().stream()
                    .mapToDouble(paths::getWeight)
                    .max()
                    .orElse(0);

            if (eccentricity < minEccentricity) {
                minEccentricity = eccentricity;
                center = source;
            }
        }

        return center;
    }

    protected VertexPosition getPosition(Graph<Integer, DefaultEdge> graph, Integer target,
                                         VertexPosition light1, VertexPosition light2, VertexPosition light3) {
        BFSShortestPath<Integer, DefaultEdge> shortestPaths = new BFSShortestPath<>(graph);

        var distance1 = shortestPaths.getPath(target, light1.id()).getLength();
        var distance2 = shortestPaths.getPath(target, light2.id()).getLength();
        var distance3 = shortestPaths.getPath(target, light3.id()).getLength();

        int minX = Stream.of(light1.x() - distance1, light2.x() - distance2, light3.x() - distance3).max(Integer::compareTo).orElse(-1);
        int maxX = Stream.of(light1.x() + distance1, light2.x() + distance2, light3.x() + distance3).min(Integer::compareTo).orElse(-1);
        int minY = Stream.of(light1.y() - distance1, light2.y() - distance2, light3.y() - distance3).max(Integer::compareTo).orElse(-1);
        int maxY = Stream.of(light1.y() + distance1, light2.y() + distance2, light3.y() + distance3).min(Integer::compareTo).orElse(-1);

        VertexPosition position = null;

        while (position == null) {
            int x = minX;
            while (x <= maxX && position == null) {
                int y = minY;
                while (y <= maxY && position == null) {
                    if (Math.abs(x - light1.x()) + Math.abs(y - light1.y()) == distance1 &&
                            Math.abs(x - light2.x()) + Math.abs(y - light2.y()) == distance2 &&
                            Math.abs(x - light3.x()) + Math.abs(y - light3.y()) == distance3) {
                        position = new VertexPosition(target, x, y);
                    }
                    y++;
                }
                x++;
            }
        }

        return position;
    }
}
