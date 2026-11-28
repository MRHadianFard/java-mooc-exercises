
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class RecordsFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        
        System.out.println("Name of the file:");
        String name = scanner.nextLine();
        
        try (Scanner scan = new Scanner(Paths.get(name))) {
            while(scan.hasNextLine()) {
                list.add(scan.nextLine());
            }
        } catch (Exception e) {
        }

        for (String string : list) {
            String[] parts = string.split(",");
            System.out.print(parts[0] + ", ");
            if (Integer.valueOf(parts[1]) != 1) {
                System.out.print("age: " + Integer.valueOf(parts[1]) + " years");
            } else {
                System.out.print("age: " + Integer.valueOf(parts[1]) + " year");
            }
            System.out.println("");
        }

    }
}
