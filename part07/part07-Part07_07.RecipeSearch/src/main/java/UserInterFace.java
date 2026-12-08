
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author 11
 */
public class UserInterFace {

    private Scanner scanner;

    public UserInterFace(Scanner scanner) {
        this.scanner = scanner;
    }

    public void start() {

        System.out.print("File to read: ");
        String fileName = scanner.nextLine();

        RecipesReader reader = new RecipesReader();
        reader.readFile(fileName);

        while (true) {

            System.out.println("Commands:\n"
                    + "list - lists the recipes\n"
                    + "stop - stops the program\n"
                    + "find name - searches recipes by name\n"
                    + "find cooking time - searches recipes by cooking time");

            System.out.print("Enter command: ");
            String command = scanner.nextLine();

            if (command.equals("list")) {
                System.out.println("Recipes:");
                for (Recipes recipe : reader.getArray()) {
                    System.out.println(recipe);
                }
            }

            if (command.equals("stop")) {
                return;
            }

            if (command.equals("find name")) {
                System.out.print("Searched word: ");
                String name = scanner.nextLine();
                ArrayList<Recipes> list = reader.containName(name);
                System.out.println("Recipes:");
                for (Recipes recipes : list) {
                    System.out.println(recipes);
                }
            }

            if (command.equals("find cooking time")) {
                System.out.println("Max cooking time: ");
                int num = Integer.valueOf(scanner.nextLine());
                ArrayList<Recipes> list = reader.cookTime(num);
                System.out.println("Recipes:");
                for (Recipes recipes : list) {
                    System.out.println(recipes);
                }
            }

            if (command.equals("find ingredient")) {
                System.out.println("Ingredient: ");
                String name = scanner.nextLine();
                ArrayList<Recipes> list = reader.hasIngredient(name);
                System.out.println("Recipes:");
                for (Recipes recipes : list) {
                    System.out.println(recipes);
                }
            }
        }
    }
}
