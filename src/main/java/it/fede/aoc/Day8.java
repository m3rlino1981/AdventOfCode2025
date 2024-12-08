package it.fede.aoc;

import java.util.*;

record Antenna(int x,
               int y) {

}

record Antinode(int x,
                int y) {

}

public class Day8 {

    static String input = """
            ............
            ........0...
            .....0......
            .......0....
            ....0.......
            ......A.....
            ............
            ............
            ........A...
            .........A..
            ............
            ............
            """;



    public static void main(String[] args) {
        long sum = getSolutionPart1(inputTrue);

        System.out.println("Sum : " + sum);

        long sum2 = getSolutionPart2(inputTrue);

        System.out.println("Sum2 : " + sum2);
    }

    public static long getSolutionPart1(String input) {
        List<List<String>> lists = buildListOfListFromInput(input);
        ArrayList<List> listHashes = buildListOfListEmptyCellsFromInput(input);
        Map<String, List<Antenna>> mapOfAntennas = buildMapFromAntennas(lists);
        int upperX = calculateUpperX(lists);
        int upperY = calculateUpperY(lists);
        listHashes = addAntinodes(mapOfAntennas, listHashes, upperX, upperY);

        printList(listHashes);

        return listHashes.stream().flatMap(Collection::stream).filter(x -> x.equals("#")).count();
    }

    public static long getSolutionPart2(String input) {
        List<List<String>> lists = buildListOfListFromInput(input);
        ArrayList<List> listHashes = buildListOfListEmptyCellsFromInput(input);
        Map<String, List<Antenna>> mapOfAntennas = buildMapFromAntennas(lists);
        int upperX = calculateUpperX(lists);
        int upperY = calculateUpperY(lists);
        listHashes = addAntinodesRedundant(mapOfAntennas, listHashes, upperX, upperY);

        printList(listHashes);

        return listHashes.stream().flatMap(Collection::stream).filter(x -> x.equals("#")).count();
    }

    private static void printList(ArrayList<List> listHashes) {
        for (List<String> row : listHashes) {
            for (String elem : row) {
                if (!elem.equals("#")) System.out.print(" ");
                else System.out.print(elem);
            }
            System.out.print("\n");
        }
    }

    private static int calculateUpperY(List<List<String>> lists) {
        if (lists.isEmpty()) return 0;
        return lists.stream().findFirst().orElseThrow().size();
    }

    private static int calculateUpperX(List<List<String>> lists) {
        return lists.size();
    }

    private static ArrayList<List> addAntinodes(Map<String, List<Antenna>> mapOfAntennas, ArrayList<List> listHashes, int upperX, int upperY) {

        for (String symbolAntenna : mapOfAntennas.keySet()) {
            List<Antenna> antennas = mapOfAntennas.get(symbolAntenna);

            for (int i = 0; i < antennas.size() - 1; i++) {
                for (int j = i + 1; j < antennas.size(); j++) {
                    List<Antinode> antinodes = calculateAntinodePair(antennas.get(i), antennas.get(j));
                    for (Antinode antinode : antinodes) {
                        if (isRight(antinode.x(), 0, upperX)
                                && isRight(antinode.y(), 0, upperY)) {
                            listHashes.get(antinode.x()).set(antinode.y(), "#");
                        }
                    }
                }
            }

        }


        return listHashes;
    }

    private static ArrayList<List> addAntinodesRedundant(Map<String, List<Antenna>> mapOfAntennas, ArrayList<List> listHashes, int upperX, int upperY) {

        int countTotal = 0;
        for (String symbolAntenna : mapOfAntennas.keySet()) {
            List<Antenna> antennas = mapOfAntennas.get(symbolAntenna);

            for (int i = 0; i < antennas.size() - 1; i++) {
                for (int j = i + 1; j < antennas.size(); j++) {
                    List<Antinode> antinodes = calculateAntinodePairRedundant(antennas.get(i), antennas.get(j), (int) Math.sqrt(upperX * upperX + upperY * upperY));
                    for (Antinode antinode : antinodes) {
                        if (isRight(antinode.x(), 0, upperX)
                                && isRight(antinode.y(), 0, upperY)) {
                            listHashes.get(antinode.x()).set(antinode.y(), "#");
                            countTotal++;
                        }
                    }
                }
            }

        }
        System.out.println("CountTotal:"+countTotal);



        return listHashes;
    }

    private static List<Antinode> calculateAntinodePairRedundant(Antenna antenna, Antenna antenna1, int upperLimit) {
        int differenceX = antenna1.x() - antenna.x();
        int differenceY = antenna1.y() - antenna.y();
        List result = new ArrayList();
        for (int i = 0; i < upperLimit + 1; i++) {
            result.addAll(List.of(
                    new Antinode(antenna.x() - i* differenceX, antenna.y() - i* differenceY),
                    new Antinode(antenna1.x() + i*  differenceX, antenna1.y() + i* differenceY)));
         }

        return result;

    }

    private static boolean isRight(int y, int i, int upperY) {
        return y >= 0 && y < upperY;
    }

    private static List<Antinode> calculateAntinodePair(Antenna antenna, Antenna antenna1) {
        int differenceX = antenna1.x() - antenna.x();
        int differenceY = antenna1.y() - antenna.y();
        return List.of(
                new Antinode(antenna.x() - differenceX, antenna.y() - differenceY),
                new Antinode(antenna1.x() + differenceX, antenna1.y() + differenceY)
        );

    }

    private static Map<String, List<Antenna>> buildMapFromAntennas(List<List<String>> lists) {
        Map<String, List<Antenna>> result = new HashMap<>();
        for (int i = 0; i < lists.size(); i++) {
            for (int j = 0; j < lists.get(i).size(); j++) {
                String cell = lists.get(i).get(j);
                if (!cell.equals(".")) {
                    if (result.get(cell) == null) result.put(cell, new ArrayList<>());
                    result.get(cell).add(new Antenna(i, j));
                }
            }
        }

        return result;
    }

    private static ArrayList<List> buildListOfListEmptyCellsFromInput(String input) {
        return new ArrayList<List>(Arrays.stream(input.split("\n"))
                .map(x ->
                        new ArrayList<String>(Arrays
                                .stream(x.split(""))
                                .map(y -> "")
                                .toList()))
                .toList());
    }

    private static List<List<String>> buildListOfListFromInput(String input) {
        return Arrays.stream(input.split("\n")).map(x -> Arrays.stream(x.split("")).toList()).toList();
    }


    static String inputTrue = """
            .....E........................s.......n.........g.
            .............................c............4.......
            ........................................4.........
            ....................................5.....e.......
            ...............p...........c......................
            ....h................s...................e........
            h..................1...........s..Ke............C.
            .......................1...............g.....KC...
            ........8.......B.....p..kc................K..e.X.
            ...b.........pI...k..................r.........C.X
            ...........................5.n............R.r.....
            j......Z....tApE..............c....5..g.X.........
            ............E..L......5............X..............
            b...................D...................K.....R..4
            ..k..D.....h..A...........L.1.....................
            .j...........h......B.......A.....................
            .........I......b..................4.......r....0.
            .................B.n..........G...................
            ..........9.I...............U...................2.
            .........Doy........s...............U....R........
            ..........................G.....V............R....
            ...z.o.......I..E....t.....G..n....3..............
            .Z.........Aj..................W.......M.U........
            ..Z......k......O....W.....U........M.......0.....
            .....z......o.O..........a....ZG..................
            ........L..........Y............a.................
            ......D8t...S.......WO............................
            ......1P..........WO.9..F.w........Q..d....0......
            ..........y............................x..........
            ............z..........w.........J................
            .o...t..P.........w..B......F....v........x....2..
            y..8...........v.......M.................x.......2
            .....y..........z..N...H.......6........a.........
            ....N.S............H...................a..........
            N........S..........v........m....................
            ......8...........H........7x....6.l..............
            .............q.P...............w..m...............
            .....S......................7.6.......T...........
            ...............................0....3.6....J......
            ...N..........v.................m.......3.l.J.....
            ...........................F..d....7.3............
            ...............u..................................
            .V....Y..u..........H.......J.............T.......
            .......V...q...................d..fF.............T
            ..u................................f.....T......l.
            ..................................i...............
            ...Y......M.........................7.............
            ............Y...........9............f2..m..Q.....
            .....................i.9........fd.......l....Q...
            V.........q................i......................
            """;

}
