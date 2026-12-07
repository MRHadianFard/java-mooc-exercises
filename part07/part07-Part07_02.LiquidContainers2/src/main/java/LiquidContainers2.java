
import java.util.Scanner;

public class LiquidContainers2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Container first = new Container();
        Container second = new Container();

        while (true) {

            System.out.println("First: " + first.toString());
            System.out.println("Second: " + second.toString());
            String input = scan.nextLine();
            if (input.equals("quit")) {
                break;
            }

            String command[] = input.split(" ");
            int value = Integer.valueOf(command[1]);
            
            if (command[0].equals("add")) {
                first.add(value);
            }
            
            if (command[0].equals("move")) {
                if (second.contains() + value > 100) {
                    second.add(100);
                    first.remove(value);
                    continue;
                }
                if (value > first.contains()) {
                    second.add(first.contains());
                    first.remove(100);
                    continue;
                }
                second.add(value);
                first.remove(value);
            }
            
            if (command[0].equals("remove")) {
                second.remove(value);
            }
        }
    }

}
