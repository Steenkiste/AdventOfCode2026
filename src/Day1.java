import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Day1 {
    static final String DAY = "01";

    static long part1(List<String> lines) {
        Map<Long, Long> map = lines.stream()
                .map(Long::parseLong)
                .collect(Collectors.groupingBy(
                        x -> x,
                        Collectors.counting()
                ));

        List<Long> result = map.entrySet().stream()
                .sorted((a,b) -> Long.compare(b.getValue(), a.getValue()))
                .map(Map.Entry::getKey)
                .toList();

        return result.get(0).longValue() * result.get(1).longValue() * result.get(2).longValue();
    }

    static long part2(List<String> lines) {
        Map<Long, Long> map = lines.stream()
                .map(Long::parseLong)
                .collect(Collectors.groupingBy(
                        x -> x,
                        Collectors.counting()
                ));

        List<Long> result = map.entrySet().stream()
                .sorted(Comparator.comparingLong(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .toList();

        return result.get(0).longValue() * result.get(1).longValue() * result.get(2).longValue();
    }

    public static void main(String[] args) throws IOException {
        run("Exemple", "src/inputs/" + DAY + "-exemple.txt");
        run("Input", "src/inputs/" + DAY + ".txt");
    }

    static void run(String name, String file) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(file));

        System.out.println("--- " + name + " ---");
        System.out.println("Part 1: " + part1(lines));
        System.out.println("Part 2: " + part2(lines));
    }
}
