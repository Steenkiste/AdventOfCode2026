import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day2 {
    static private long convert(Character c) {
        if (c.equals('r')) {
            return 0;
        } else if (c.equals('o')) {
            return 1L;
        } else if (c.equals('y')) {
            return 2L;
        } else if (c.equals('g')) {
            return 3L;
        } else if (c.equals('b')) {
            return 4L;
        }  else if (c.equals('v')) {
            return 5L;
        }
        return 0L;
    }

    static long part1(List<String> lines) {
        String program = lines.get(0);
        long result = 0;
        long currentPosition = 0;

        for (int i = 0; i < program.length(); i++) {
            long target = convert(program.charAt(i));

            if (target < currentPosition) {
                result += (target + 6) - currentPosition;
                currentPosition = result % 6;
            }
            else if (target - currentPosition == 0) {
                result += 6;
                currentPosition = result % 6;
            } else  {
                result += target - currentPosition;
                currentPosition = result % 6;
            }
        }

        return result;
    }

    private static String newProgram(char c, long number) {
        if (number <= 0 ) return "";

        String result = "";
        for (int i=0; i<number; i++) {
            result += c;
        }

        return result;
    }

    static long part2(List<String> lines) {
        Map<Character, Long> map = lines.getFirst().chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()));

        String order = "rvbgyo";
        StringBuilder result = new StringBuilder();
        for (char c : order.toCharArray()) {
            result.append(newProgram(c, map.getOrDefault(c, 0L)));
        }

        return part1(List.of(result.toString()));
    }

    public static void main(String[] args) throws IOException {
        System.out.println("--- Part 1 ---");
        Runner.exemple("02/part1/exemple01.txt", Day2::part1, 11);
        Runner.exemple("02/part1/exemple02.txt", Day2::part1, 30);
        Runner.exemple("02/part1/exemple03.txt", Day2::part1, 35);
        Runner.input("02/input.txt", Day2::part1);

        System.out.println();
        System.out.println("--- Part 2 ---");
        Runner.exemple("02/part2/exemple01.txt", Day2::part2, 33);
        Runner.exemple("02/part2/exemple02.txt", Day2::part2, 55);
        Runner.exemple("02/part2/exemple03.txt", Day2::part2, 103);
        Runner.input("02/input.txt", Day2::part2);
    }
}
