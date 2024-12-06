package it.fede.aoc;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class Day6 {




    public static void main(String[] args) {
        long sum = getPart1();

        System.out.println("Sum:" + sum);

//        long sum2 = getPart2();
//
//        System.out.println("Sum2:" + sum2);
    }

    private static long getPart1() {


        return -1;
    }



    private static List<List<String>> buildListOfList(String input) {
        return Arrays.asList(input.split("\n"))
                .stream()
                .map(x -> Arrays.asList(x.split("")))
                .toList();
    }

    static String inputTrue = """
           """;
}
