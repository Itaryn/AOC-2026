package org.itaryn.aoc.day5;

import jakarta.enterprise.inject.Instance;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class Day5Test {
    @Mock
    private Instance<IButtonFactory> factories;

    public static Stream<Arguments> provideButtons() {
        return Stream.of(
                Arguments.of("[1]", new AddButton(1)),
                Arguments.of("[5]", new AddButton(5)),
                Arguments.of("[*2]", new MultiplyButton(2)),
                Arguments.of("[*9]", new MultiplyButton(9)),
                Arguments.of("[/5]", new DivideButton(5)),
                Arguments.of("[/2]", new DivideButton(2)),
                Arguments.of("[1->2]", new ReplaceButton(1, 2)),
                Arguments.of("[5->8]", new ReplaceButton(5, 8)),
                Arguments.of("[oct]", new OctalButton()),
                Arguments.of("[bksp]", new BackspaceButton())
        );
    }

    private void mockFactories() {
        when(factories.stream()).thenAnswer(invocation -> Stream.of(
                new AddButtonFactory(),
                new BackspaceButtonFactory(),
                new DivideButtonFactory(),
                new MultiplyButtonFactory(),
                new OctalButtonFactory(),
                new ReplaceButtonFactory()
        ));
    }

    @Test
    void getFirstStar_shouldReturn4268_ifExample() throws IOException {
        mockFactories();
        assertEquals("4268", new Day5(null, factories).getFirstStar("src/test/resources/day5/example.txt"));
    }

    @Test
    void getSecondStar_shouldReturn35332647_ifExample() throws IOException {
        mockFactories();
        assertEquals("35332647", new Day5(null, factories).getSecondStar("src/test/resources/day5/example.txt"));
    }

    @Test
    void readInput_shouldReturnButtons_ifExample() throws IOException {
        mockFactories();
        List<IButton> expected = List.of(
                new AddButton(9),
                new MultiplyButton(9),
                new DivideButton(2),
                new ReplaceButton(1, 9),
                new OctalButton(),
                new BackspaceButton()
        );

        assertEquals(expected, new Day5(null, factories).readInput("src/test/resources/day5/example.txt"));
    }

    @ParameterizedTest
    @MethodSource("provideButtons")
    void makeButton_shouldMakeButtons(String button, IButton expected) {
        mockFactories();
        assertEquals(expected, new Day5(null, factories).makeButton(button));
    }

    @Test
    void getAllPossibleTimes_shouldReturnAllPossibleValues_ifExample() {
        List<IButton> buttons = List.of(
                new AddButton(9),
                new MultiplyButton(9),
                new DivideButton(2),
                new ReplaceButton(1, 9),
                new OctalButton(),
                new BackspaceButton()
        );

        Set<Integer> expected = Set.of(0, 1, 2, 4, 5, 8, 9, 11, 13, 36, 40, 49, 81, 89, 99, 119, 121, 143, 729, 819, 891, 999);

        assertEquals(expected, new Day5(null, null).getAllPossibleTimes(buttons, 0, 3));
    }
}