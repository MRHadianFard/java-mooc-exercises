
import java.util.Scanner;

public class LiquidContainers2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Container first = new Container();
        Container second = new Container();

        while (true) {
            System.out.println("First: " + first);
            System.out.println("Second: " + second);

            String input = scan.nextLine();
            if (input.equals("quit")) {
                break;
            }

            String[] command = input.split(" ");
            int value = Integer.valueOf(command[1]);

            switch (command[0]) {
                case "add":
                    first.add(value);
                    break;
                case "move":
                    int amount = Math.min(value, first.contains());
                    second.add(amount);
                    first.remove(value);
                    break;
                case "remove":
                    second.remove(value);
                    break;
                default:
                    break;
            }

        }
    }

}
