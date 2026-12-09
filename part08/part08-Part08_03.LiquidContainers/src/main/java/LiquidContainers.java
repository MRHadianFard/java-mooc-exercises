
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

            String[] command = input.split(" ");
            int value = Integer.valueOf(command[1]);

            switch (command[0]) {
                case "add": {
                    if (value < 0) {
                        continue;
                    }
                    int amount = Math.min(value, 100 - first);
                    first += amount;
                    break;
                }
                case "move": {
                    if (value < 0) {
                        continue;
                    }
                    int amount = Math.min(first, value);
                    int transferd = Math.min(amount, 100 - second);
                    second += transferd;
                    first -= amount;
                    break;
                }
                case "remove": {
                    if (value < 0) {
                        continue;
                    }
                    int amount = Math.min(value, second);
                    second -= amount;
                    break;
                }
                default:
                    break;
            }

        }
    }

}
