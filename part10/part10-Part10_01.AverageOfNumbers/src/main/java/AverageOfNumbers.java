
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AverageOfNumbers {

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
        
        double avg = list.stream().mapToInt(num -> Integer.valueOf(num)).average().getAsDouble();
        System.out.println("average of the numbers: " + avg);

    }
}
