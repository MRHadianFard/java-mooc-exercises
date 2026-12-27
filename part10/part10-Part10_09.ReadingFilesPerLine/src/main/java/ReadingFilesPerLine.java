
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;


public class ReadingFilesPerLine {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // test the method here

    }
    
    public static List<String> read(String file) {
        ArrayList<String> list = new ArrayList<>();
        try(Stream<String> texts = Files.lines(Paths.get(file))) {
            texts.forEach(v -> list.add(v));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

}
