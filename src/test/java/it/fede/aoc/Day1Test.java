package it.fede.aoc;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day1Test {
    static String input = """
3   4
4   3
2   5
1   3
3   9
3   3
            """;

    Day1 sut;
    @Test
    void hello() {
        assertEquals (11, Day1.getSolutionFirstDay(input));

    }


}