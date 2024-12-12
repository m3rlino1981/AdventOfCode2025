package it.fede.aoc;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


public class Day11 {

    static String input = """
            0 1 10 99 999""";

    static String input2 = """
            125 17""";

    public static void main(String[] args) {
        long sum = getPart1(inputTrue, 25);

        System.out.println("Sum : " + sum);

        long sum2 = getPart2(inputTrue, 75);

        System.out.println("Sum2 : " + sum2);
    }

    private static long getPart1(String input, int blinks) {

        List<String> list = createList(input);
        List resultList = list;
        for (int i = 0; i < blinks; i++) {
            resultList = createNewList(resultList);
            System.out.println("Blink:" + i + ",resultSize:" + resultList.size());
        }

        resultList.forEach(x -> System.out.println(x + " "));

        return resultList.size();
    }

    private static long getPart2(String input, int blinks) {

        List<String> list = createList(input);
        Map<String, Long> mapOfOccurrence = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Map<String, Long> resultList = mapOfOccurrence;
        for (int i = 0; i < blinks; i++) {
            resultList = createNewMap(resultList);
            System.out.println("Blink:" + i + ",resultSize:" + resultList.size());
        }

        // resultList.forEach(x -> System.out.println(x + " "));

        return resultList.values().stream().mapToLong(x -> x).sum();
    }

    private static Map<String, Long> createNewMap(Map<String, Long> resultList) {
        Map<String, Long> newHashMap = resultList.entrySet().stream()
                .collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue()));

        for(Map.Entry<String,Long> entry: resultList.entrySet()   .stream().filter(stringLongEntry -> stringLongEntry.getValue() > 0).toList()){
            String s = entry.getKey();
            Long times = entry.getValue();

            newHashMap.put(s, newHashMap.get(s)-times);

            if (s.equals("0")) {
                Long value = newHashMap.get("1");
                if (value == null)
                    newHashMap.put("1", times);
                else
                    newHashMap.put("1", value + times);

            } else if (s.length() % 2 == 0) {
                if (newHashMap.get(s.substring(0, s.length() / 2)) == null)
                    newHashMap.put(s.substring(0, s.length() / 2), times);
                else
                    newHashMap.put(s.substring(0, s.length() / 2), newHashMap.get(s.substring(0, s.length() / 2)) + times);

                if (newHashMap.get(trimLeadingZeroes(s.substring(s.length() / 2, s.length()))) == null)
                    newHashMap.put(trimLeadingZeroes(s.substring(s.length() / 2, s.length())), times);
                else
                    newHashMap.put(trimLeadingZeroes(s.substring(s.length() / 2, s.length())), newHashMap.get(trimLeadingZeroes(s.substring(s.length() / 2, s.length()))) + times);


            } else {
                if (newHashMap.get(String.valueOf(Long.parseLong(s) * 2024)) == null)
                    newHashMap.put(String.valueOf(Long.parseLong(s) * 2024), times);
                else
                    newHashMap.put(String.valueOf(Long.parseLong(s) * 2024), newHashMap.get(String.valueOf(Long.parseLong(s) * 2024)) + times);
            }
        }

        return newHashMap;
    }

    private static long getPart2ListLong(String input, int blinks) {

        List<Long> list = createListLong(input);
        List<Long> resultList = new ArrayList();
        for (int j = 0; j < list.size(); j++) {
            List<Long> resultSingleElement = List.of(list.get(j));
            for (int i = 0; i < blinks; i++) {

                resultSingleElement = createNewListLong(resultSingleElement);
                System.out.println("Blink:" + i);
            }

            resultList.addAll(resultSingleElement);
        }

        resultList.forEach(x -> System.out.println(x + " "));

        return resultList.size();
    }

    private static List<Integer> createNewListInt(List<Integer> resultSingleElement) {
        return resultSingleElement.stream().map(s -> {
            String elemString = s.toString();
            if (s.equals(0)) return List.of(1);
            else if (elemString.length() % 2 == 0) return
                    List.of(
                            Integer.parseInt(elemString.substring(0, elemString.length() / 2)),
                            Integer.parseInt(trimLeadingZeroes(elemString.substring(elemString.length() / 2, elemString.length())))
                    );
            else return List.of(s * 2024);
        }).flatMap(Collection::stream).toList();
    }

    private static List<Long> createNewListLong(List<Long> resultSingleElement) {
        return resultSingleElement.stream().map(s -> {
            String elemString = s.toString();
            if (s.equals(0)) return List.of(1L);
            else if (elemString.length() % 2 == 0) return
                    List.of(
                            Long.parseLong(elemString.substring(0, elemString.length() / 2)),
                            Long.parseLong(trimLeadingZeroes(elemString.substring(elemString.length() / 2, elemString.length())))
                    );
            else return List.of(s * 2024L);
        }).flatMap(Collection::stream).toList();
    }

    private static String[] createStringArray(String input) {
        return input.split(" ");
    }

    static List<List<String>> splitConventional(List<String> input) {
        List<List<String>> result = new ArrayList<>();
        int prev = 0;

        for (int cur = 0; cur < input.size(); cur++) {
            if (input.get(cur) == null) {
                result.add(input.subList(prev, cur));
                prev = cur + 1;
            }
        }
        result.add(input.subList(prev, input.size()));

        return result;
    }

    private static long getPart2Chars(String input, int blinks) {
        char[] list = input.toCharArray();
        char[] resultList = list;
        for (int i = 0; i < blinks; i++) {
            resultList = createNewArray(resultList);
            System.out.println("Blink " + i + ",resultPartial:" + countSpaces(resultList));
        }

        System.out.println(resultList);

        return countSpaces(resultList);

    }

    private static long getPart2Int(String input, int blinks) {
        int[] list = Arrays.stream(input.split(" ")).mapToInt(x -> Integer.parseInt(x)).toArray();
        int[] resultList = list;
        for (int i = 0; i < blinks; i++) {
            resultList = createNewIntArray(resultList);
            System.out.println("Blink " + i + ",resultPartial:" + resultList.length);
        }

        System.out.println(resultList);

        return resultList.length;

    }

    private static long countSpaces(char[] resultList) {
        long totalSpaces = 0;
        for (int i = 0; i < resultList.length; i++) {
            if (resultList[i] == ' ')
                totalSpaces++;
        }
        return totalSpaces;
    }

    private static char[] createNewArray(char[] resultList) {

        char[] resultChar = new char[0];
        String accumulator = new String();
        for (int i = 0; i < resultList.length; i++) {
            if (resultList[i] != ' ')
                accumulator = accumulator.concat(new String(new char[]{resultList[i]}));
            if (resultList[i] == ' ' || i == resultList.length - 1) {
                if (accumulator.equals("0")) resultChar = new String(resultChar).concat(new String("1 ")).toCharArray();
                else if (accumulator.length() % 2 == 0)
                    resultChar = new String(resultChar).concat(
                            accumulator.substring(0, accumulator.length() / 2) + " ").concat(
                            trimLeadingZeroes(accumulator.substring(accumulator.length() / 2, accumulator.length())).concat(" ")
                    ).toCharArray();
                else
                    resultChar = new String(resultChar).concat(String.valueOf(Long.parseLong(accumulator) * 2024)).concat(" ").toCharArray();
                accumulator = new String();
            }

        }
        return resultChar;
    }

    private static List createNewList(List<String> list) {
        return list.stream().map(s -> {
            if (s.equals("0")) return List.of(s.replace("0", "1"));
            else if (s.length() % 2 == 0) return
                    List.of(
                            s.substring(0, s.length() / 2),
                            trimLeadingZeroes(s.substring(s.length() / 2, s.length()))
                    );
            else return List.of(String.valueOf(Long.parseLong(s) * 2024));
        }).flatMap(Collection::stream).toList();
    }

    private static String[] createNewStringArray(String[] list) {
        String[] resultStrings = new String[0];
        String[] resultList = new String[0];
        int j = 0;
        for (int i = 0; i < list.length; i++) {

            String element = list[i];
            if (element.equals("0")) resultList = push(resultList, "1");
            else if (element.length() % 2 == 0) {
                resultList = push(resultList,
                        element.substring(0, element.length() / 2));

                resultList = push(resultList, trimLeadingZeroes(element.substring(element.length() / 2, element.length())));
            } else
                resultList = push(resultList,
                        String.valueOf(Long.parseLong(element) * 2024));


        }
        return resultList;
    }

    private static int[] createNewIntArray(int[] list) {
        int[] resultStrings = new int[0];
        int[] resultList = new int[0];
        int j = 0;
        for (int i = 0; i < list.length; i++) {

            int element = list[i];
            String elemString = String.valueOf(element);
            if (element == 0) resultList = pushInt(resultList, 1);
            else if (elemString.length() % 2 == 0) {
                resultList = pushInt(resultList,
                        Integer.parseInt(elemString.substring(0, elemString.length() / 2)));

                resultList = pushInt(resultList, Integer.parseInt(trimLeadingZeroes(elemString.substring(elemString.length() / 2, elemString.length()))));
            } else
                resultList = pushInt(resultList,
                        element * 2024);


        }
        return resultList;
    }

    private static String[] push(String[] array, String push) {
        String[] longer = new String[array.length + 1];
        for (int i = 0; i < array.length; i++)
            longer[i] = array[i];
        longer[array.length] = push;
        return longer;
    }

    private static int[] pushInt(int[] array, int push) {
        int[] longer = new int[array.length + 1];
        for (int i = 0; i < array.length; i++)
            longer[i] = array[i];
        longer[array.length] = push;
        return longer;
    }

    private static String trimLeadingZeroes(String substring) {
        return String.valueOf(Long.parseLong(substring));
    }

    private static List<String> createList(String input) {
        return Arrays.asList(input.split(" "));
    }

    private static List<Long> createListLong(String input) {
        return Arrays.asList(input.split(" ")).stream().mapToLong(Long::parseLong).mapToObj(x -> x).toList();
    }


    static String inputTrue = """
            2 77706 5847 9258441 0 741 883933 12""";
}
