
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int first = 0;
        int second = 0;

        while (true) {
            System.out.println("First: " + first + "/100");
            System.out.println("Second: " + second + "/100");
            String input = scan.nextLine();
            if (input.equals("quit")) {
                break;
            }
            
            String command[] = input.split(" ");
            int value = Integer.valueOf(command[1]);
            
            if (command[0].equals("add")) {
                
                if (value < 0) {
                    continue;
                }
                if (first + value > 100) {
                    first = 100;
                    continue;
                }
                first += value;
            }
            
            if (command[0].equals("move")) {
                
                if (value < 0) {
                    continue;
                }
                if (second + value > 100) {
                    second = 100;
                    first -= value;
                    continue;
                }
                if (value > first) {
                    second += first;
                    first = 0;
                    continue;
                }
                second += value;
                first -= value;
            }
            
            if (command[0].equals("remove")) {
                
                if (value < 0) {
                    continue;
                }
                if (value > second) {
                    second = 0;
                    continue;
                }
                second -= value;
            }
        }
    }

}
