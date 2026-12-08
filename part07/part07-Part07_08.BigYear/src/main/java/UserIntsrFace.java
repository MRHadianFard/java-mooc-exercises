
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
public class UserIntsrFace {
    private Scanner scanner;
    private BirdsDatabase list;
    
    public UserIntsrFace(Scanner scanner, BirdsDatabase list) {
        this.scanner = scanner;
        this.list = list;
    }
    
    public void start() {
        while (true) {            
            System.out.print("?");
            String command = scanner.nextLine();
            
            if (command.equals("Quit")) {
                break;
            }
            
            if (command.equals("Add")) {
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Name in Latin: ");
                String latinName = scanner.nextLine();
                
                Bird bird = new Bird(name, latinName);
                
                list.add(bird);
            }
            
            if (command.equals("Observation")) {
                System.out.print("Bird? ");
                String name = scanner.nextLine();
                Bird bird = list.searchBird(name);
                if (bird != null) {
                    bird.observation();
                } else {
                    System.out.println("Not a bird!");
                }
            }
            
            if (command.equals("All")) {
                list.printAll();
            }
            
            if (command.equals("One")) {
                System.out.print("Bird? ");
                String name = scanner.nextLine();
                Bird bird = list.searchBird(name);
                if (bird != null) {
                    System.out.println(bird);;
                } else {
                    System.out.println("Not a bird!");
                }
            }
        }
    }
}
