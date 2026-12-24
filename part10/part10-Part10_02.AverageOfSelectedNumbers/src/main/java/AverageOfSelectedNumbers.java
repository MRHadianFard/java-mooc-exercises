
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AverageOfSelectedNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Write your program here
        System.out.println("Input numbers, type \"end\" to stop.");
        List<String> list = new ArrayList<>();
        
        while (true) {            
            String value = scanner.nextLine();
            if (value.equals("end")) {
                break;
            }
            
            list.add(value);
        }
        
        System.out.println("Print the average of the negative numbers or the positive numbers? (n/p)");
        String string = scanner.nextLine();
        
        if (string.equals("n")) {
            double avg = list.stream().mapToInt(v -> Integer.valueOf(v)).filter(v -> v < 0).average().getAsDouble();
            System.out.println("Average of the negative numbers: " + avg);
        } else {
            double avg = list.stream().mapToInt(v -> Integer.valueOf(v)).filter(v -> v > 0).average().getAsDouble();
            System.out.println("Average of the positive numbers: " + avg);
        }
        

    }
}
