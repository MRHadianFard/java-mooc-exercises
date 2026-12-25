
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrintingUserInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<String> list = new ArrayList<>();
        
        while (true) {            
            String string = scanner.nextLine();
            if (string.equals("")) {
                break;
            }
            list.add(string);
        }
        
        list.stream().forEach(v -> System.out.println(v));
    }
}
