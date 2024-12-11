package it.fede.aoc;

import java.util.*;


class Node {
    int x;
    int y;
    int value;

    public Node(int x, int y, int value) {
        this.x = x;
        this.y = y;
        this.value = value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Node node = (Node) o;
        return x == node.x && y == node.y && value == node.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y, value);
    }

    List<Node> nodesList = new ArrayList<>();

    @Override
    public String toString() {
        return "[x:" + x + ",y:" + y + "]";
    }
}


enum Direction {
    N(0), E(1), S(2), O(3);

    private int numVal;

    Direction(int numVal) {
        this.numVal = numVal;
    }

    public int getNumVal() {
        return numVal;
    }

    public static Direction fromString(int text) {
        for (Direction b : Direction.values()) {
            if (b.numVal == text) {
                return b;
            }
        }
        return null;
    }
}

public class Day10 {

    static String input = """
            0123
            1234
            8765
            9876
            """;

    static String input2= """
            ...0...
            ...1...
            ...2...
            6543456
            7.....7
            8.....8
            9.....9
            """;
    static String input4= """
            .....0.
            ..4321.
            ..5..2.
            ..6543.
            ..7..4.
            ..8765.
            ..9....
            """;

    static String input3= """
            89010123
            78121874
            87430965
            96549874
            45678903
            32019012
            01329801
            10456732
            """;


    public static void main(String[] args) {
        long sum = getPart1(input);

        System.out.println("Sum : " + sum);

        long sum2 = getPart2(inputTrue);

        System.out.println("Sum2 : " + sum2);
    }

    private static long getPart1(String input) {

        List<List<String>> map = createMap(input);

        long paths=  lookForPaths(map);

//        resultBlock.forEach(System.out::print);

        return paths;
    }

    private static long getPart2(String input) {

        List<List<String>> map = createMap(input);

        long paths=  lookForPaths2(map);

//        resultBlock.forEach(System.out::print);

        return paths;
    }

    private static long lookForPaths(List<List<String>> map) {
        Map<String, Node> solutionMaps = new HashMap<>();
        Map<String,Set<Node>> mapOfNines = new HashMap<>();
        for (int i = 0; i < map.size(); i++) {
            for (int j = 0; j < map.get(i).size(); j++) {
                populateSolutionsMap(map, i, j, solutionMaps, mapOfNines);
            }
        }

        return mapOfNines.keySet().stream().map(x->{
            List<Node> mainList = new ArrayList<Node>();

            mainList.addAll(mapOfNines.get(x));
            return mainList;} ).flatMap(Collection::stream).count();

    }

    private static long lookForPaths2(List<List<String>> map) {
        Map<String, Node> solutionMaps = new HashMap<>();
        Map<String,List<Node>> mapOfNines = new HashMap<>();
        for (int i = 0; i < map.size(); i++) {
            for (int j = 0; j < map.get(i).size(); j++) {
                populateSolutionsMapWithList(map, i, j, solutionMaps, mapOfNines);
            }
        }

        return mapOfNines.keySet().stream().map(x->{
            List<Node> mainList = new ArrayList<Node>();

            mainList.addAll(mapOfNines.get(x));
            return mainList;} ).flatMap(Collection::stream).count();

    }

    private static void populateSolutionsMap(List<List<String>> map, int i, int j, Map<String, Node> solutionMaps, Map<String,Set<Node>> mapOfNines) {
        Node newNode = new Node(i, j, getValue(map, i, j));
        Set setOfNines = new HashSet<>();

        if (newNode.value == 0) {
            solutionMaps.put(newNode.toString(), newNode);

            mapOfNines.put(newNode.toString(),setOfNines);
            findPathsFromNewNode(newNode, map, setOfNines);
        }

        System.out.println("Node traveled:"+newNode);
    }

    private static void populateSolutionsMapWithList(List<List<String>> map, int i, int j, Map<String, Node> solutionMaps, Map<String,List<Node>> mapOfNines) {
        Node newNode = new Node(i, j, getValue(map, i, j));
        List setOfNines = new ArrayList();

        if (newNode.value == 0) {
            solutionMaps.put(newNode.toString(), newNode);

            mapOfNines.put(newNode.toString(),setOfNines);
            findPathsFromNewNode(newNode, map, setOfNines);
        }

        System.out.println("Node traveled:"+newNode);
    }

    private static int getValue(List<List<String>> map, int i, int j) {
        return map.get(i).get(j).equals(".") ? -1 : Integer.parseInt(map.get(i).get(j));
    }

    private static void findPathsFromNewNode(Node node, List<List<String>> map, Collection<Node> listOfNines) {
        int maxX = map.size();
        int maxY = map.size() == 0 ? 0 : map.get(0).size();


        for (int i = 0; i < 4; i++) {
            if (node.value == 9) {
                listOfNines.add(node);
                break;
            }
            if (Direction.fromString(i) .equals(Direction.N) &&
                    node.x - 1 >= 0) {
                Node newNode = getNode(node, node.x - 1, node.y, map);
                if (newNode.value - node.value == 1)
                    findPathsFromNewNode(newNode, map, listOfNines);
            }
            if (Direction.fromString(i) .equals( Direction.E) &&
                    node.y + 1 < maxY) {
                Node newNode = getNode(node, node.x, node.y + 1, map);
                if (newNode.value - node.value == 1)
                    findPathsFromNewNode(newNode, map, listOfNines);
            }
            if (Direction.fromString(i) .equals( Direction.S) &&
                    node.x + 1 < maxX) {
                Node newNode = getNode(node, node.x + 1, node.y, map);
                if (newNode.value - node.value == 1)
                    findPathsFromNewNode(newNode, map, listOfNines);
            }
            if (Direction.fromString(i) .equals( Direction.O) &&
                    node.y - 1 >= 0) {
                Node newNode = getNode(node, node.x, node.y - 1, map);
                if (newNode.value - node.value == 1)
                    findPathsFromNewNode(newNode, map, listOfNines);
            }

        }
    }

    private static Node getNode(Node node, int x, int y, List<List<String>> map) {
        Node newNode = new Node(x, y, getValue(map, x, y));
        node.nodesList.add(newNode);
        return newNode;
    }

    private static List<List<String>> createMap(String input) {
        return Arrays.stream(input.split("\n"))
                .map(x -> Arrays.asList(x.split("")))
                .toList();
    }

    static String inputTrue = """
            676781023010121078756541010565410126589652103
            787692014523134569687238921076321087676543012
            896543210674013278798107831089980896567122107
            654100134985329143237356540123678925498033498
            783210325676438050123445443294541012321044589
            694309018984567267034576356789032008769655678
            345678567823432178125689219878102109678724369
            456969430214563089068701008765210234569013212
            327854321005478873879010123674377654354321001
            218901232876569912968123294589988912210132432
            107650343985567803451054387487676903432101561
            210545674783498712589965236596567876543650170
            323432185692105605678876145645430967858743289
            214981092185434104987986001034321458969801001
            105670123076393213098887632125010321578932102
            789889874101284332106798540136521230432840013
            876776965692379876087034567287650145521051224
            965460150789561045696129898398010676670569345
            234321041276432038765408765498723487989678496
            165432132345987129932317454389654395432310987
            074540122187656087801326761230101276211001236
            783458043090345196540410890121210989303456545
            892169834901210105432589789032367893456327896
            701078985810012234501678776543456302587410187
            667654856798943107657578905494543211693217896
            578983012367874038748765412387687600784506787
            457832343455465129889854307898990521099615690
            300761567854321012934781212387121434988794321
            211650434969482103245690101236012345670188760
            672349123478091014132386789845621012873279454
            589678012562182365001675632736790123964560303
            432547001601276478976543541345887654456781212
            321232118762345569885012310212994569323998800
            210321129098710378894322343200123478010878901
            300410030123601256765011056123430765430765432
            321567542034510349810782987001521894321045645
            434788601945654878725693965432676541013236012
            095699717898783965434344876501987034901107823
            187659826500192854303239884567698127872787934
            234549834410201601214138793298012016543396543
            067812765325360519871025682105623456671230123
            154908901876451456789014871234702965580145674
            233217010945962359874323960189811874495432985
            945606321034876543265221054076320432356781876
            876545432321089012100100123165410321065690165
            """;
}
