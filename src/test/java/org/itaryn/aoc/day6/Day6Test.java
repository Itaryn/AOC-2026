package org.itaryn.aoc.day6;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day6Test {

    @Test
    void getFirstStar_shouldReturn6_ifExample() throws IOException {
        assertEquals("6", new Day6(null).getFirstStar("src/test/resources/day6/example.txt"));
    }

    @Test
    void readInput_shouldReturnGraph_ifExample() throws IOException {
        Graph<Integer, DefaultEdge> expected = makeGraph();

        Graph<Integer, DefaultEdge> actual = new Day6(null).readInput("src/test/resources/day6/example.txt");

        assertEquals(expected.toString(), actual.toString());
    }

    @Test
    void getCenter_shouldReturn6_ifExample() {
        Graph<Integer, DefaultEdge> graph = makeGraph();

        assertEquals(6, new Day6(null).getCenter(graph));
    }

    @Test
    void getPosition_shouldReturnPosition_ifExample() {
        Graph<Integer, DefaultEdge> graph = makeGraph();

        VertexPosition expected = new VertexPosition(7, 12, 22);

        assertEquals(expected, new Day6(null).getPosition(
                graph,
                7,
                new VertexPosition(1, 11, 20),
                new VertexPosition(2, 10, 22),
                new VertexPosition(3, 12, 20)));
    }

    private Graph<Integer, DefaultEdge> makeGraph() {
        Graph<Integer, DefaultEdge> expected = new SimpleGraph<>(DefaultEdge.class);
        expected.addVertex(7);
        expected.addVertex(8);
        expected.addVertex(6);
        expected.addVertex(9);
        expected.addVertex(1);
        expected.addVertex(4);
        expected.addVertex(5);
        expected.addVertex(2);
        expected.addVertex(3);
        expected.addEdge(7, 8);
        expected.addEdge(6, 9);
        expected.addEdge(6, 8);
        expected.addEdge(1, 4);
        expected.addEdge(1, 6);
        expected.addEdge(5, 7);
        expected.addEdge(5, 6);
        expected.addEdge(5, 2);
        expected.addEdge(9, 2);
        expected.addEdge(9, 4);
        expected.addEdge(3, 1);
        expected.addEdge(8, 3);
        return expected;
    }
}