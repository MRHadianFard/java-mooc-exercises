
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class NumbersFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("File? ");
        String file = scanner.nextLine();
        System.out.print("Lower bound? ");
        int lowerBound = Integer.valueOf(scanner.nextLine());
        System.out.print("Upper bound? ");
        int upperBound = Integer.valueOf(scanner.nextLine());
        
        try (Scanner scan = new Scanner(Paths.get(file))) {
            while(scan.hasNextLine()) {
                list.add(Integer.valueOf(scan.nextLine()));
            }
        } catch (Exception e) {
        }
        
        int counter = 0;
        for (Integer integer : list) {
            if (integer >= lowerBound && integer <= upperBound) {
                ++counter;
            }
        }
        
        System.out.println("Numbers: " + counter);

    }

}
