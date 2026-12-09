
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NumKeeper list = new NumKeeper();

        UserInterface userInterface = new UserInterface(scanner, list);
        
        userInterface.start();
    }
}
