import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Runner {
    public interface Part {
        long solve(List<String> lines);
    }

    public static void exemple(String file, Part part, long attendu) throws IOException {
        long result = part.solve(read(file));
        String statut = result == attendu ? "Ok" : " | Erreur : " + attendu;
        System.out.println(file + " : " + result + " " + statut);
    }

    public static void input(String file, Part part) throws IOException {
        System.out.println(file + " : " + part.solve(read(file)));
    }

    private static List<String> read(String file) throws IOException {
        return Files.readAllLines(Path.of("src/inputs", file));
    }
}
