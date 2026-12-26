
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LimitedNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        List<Integer> list = new ArrayList<>();
        
        while (true) {            
            int num = Integer.valueOf(scanner.nextLine());
            if (num < 0) {
                break;
            }
            
            list.add(num);
        }
        
        list.stream().filter(v -> v <= 5 && v >= 1).forEach(System.out::println);

    }
}
