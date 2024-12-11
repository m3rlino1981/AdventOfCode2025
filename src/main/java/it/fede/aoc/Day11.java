package it.fede.aoc;

import java.util.*;


public class Day11 {

    static String input = """
            0 1 10 99 999""";

    static String input2 = """
            125 17""";

    public static void main(String[] args) {
        long sum = getPart1(inputTrue, 25);

        System.out.println("Sum : " + sum);

//        long sum2 = getPart2(inputTrue);
//
//        System.out.println("Sum2 : " + sum2);
    }

    private static long getPart1(String input, int blinks) {

        List<String> list = createList(input);
        List resultList = list;
        for (int i = 0; i < blinks; i++) {
            resultList = createNewList(resultList);
        }

        resultList.forEach(x -> System.out.println(x + " "));

        return resultList.size();
    }

    private static List createNewList(List<String> list) {
        return list.stream().map(s -> {
            if (s.equals("0")) return List.of(s.replace("0", "1"));
            else if (s.length() % 2 == 0) return
                    List.of(
                            s.substring(0, s.length() / 2),
                            trimLeadingZeroes(s.substring( s.length() / 2 ,s.length()))
                    );
            else return List.of(String.valueOf(Long.parseLong(s) * 2024));
        }).flatMap(Collection::stream).toList();
    }

    private static String trimLeadingZeroes(String substring) {
        return String.valueOf(Long.parseLong(substring));
    }

    private static List<String> createList(String input) {
        return Arrays.asList(input.split(" "));
    }


    static String inputTrue = """
            2 77706 5847 9258441 0 741 883933 12""";
}
