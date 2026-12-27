
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class LiteracyComparison {
    
    public static void main(String[] args) {

        try {
            Files.lines(Paths.get("literacy.csv")).map(v -> v.split(",")).sorted((p1,p2) -> {
                return Double.compare(Double.valueOf(p1[5]), Double.valueOf(p2[5]));
            }).forEach(v -> System.out.println(v[3] + " (" + v[4] + "), " + v[2].trim().split(" ")[0] + ", " + v[5]));
        } catch (Exception e) {
        }
        

    }
}
