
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
public class TextUI {
    private Scanner scanner;
    private SimpleDictionary simpleDictionary;
    
    public TextUI(Scanner scanner, SimpleDictionary simpleDictionary) {
        this.scanner = scanner;
        this.simpleDictionary = simpleDictionary;
    }
    
    public void start() {
        while (true) {            
            System.out.print("Command: ");
            String command = scanner.nextLine();
            
            if (command.equals("end")) {
                System.out.println("Bye bye!");
                break;
            }
            
            if (command.equals("add")) {
                System.out.print("Word: ");
                String word = scanner.nextLine();
                System.out.print("Translation: ");
                String translation = scanner.nextLine();
                
                simpleDictionary.add(word, translation);
            }
            
            if (command.equals("search")) {
                System.out.print("To be translated: ");
                String toBeTranslated = scanner.nextLine();
                
                if (simpleDictionary.translate(toBeTranslated) != null) {
                    System.out.println("Translation: " + simpleDictionary.translate(toBeTranslated));
                } else {
                    System.out.println("Word " + toBeTranslated + " was not found");
                }
            }
            
            if (!command.equals("add") && !command.equals("end") && !command.equals("search")) {
            System.out.println("Unknown command");  
            }
            
        }
    }
}
