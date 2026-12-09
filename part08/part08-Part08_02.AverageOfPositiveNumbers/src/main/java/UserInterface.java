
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
public class UserInterface {
    private Scanner scanner;
    private NumKeeper list;
    
    public UserInterface(Scanner scanner, NumKeeper list) {
        this.scanner = scanner;
        this.list = list;
    }
    
    public void start() {

        while (true) {            
            int num = Integer.valueOf(scanner.nextLine());
            
            if (num == 0) {
                break;
            }
            
            if (num > 0) {
                this.list.add(num);
            }
        }
        
        if (this.list.avrage() == 0) {
            System.out.println("Cannot calculate the average");
        } else {         
            System.out.println(this.list.avrage());
        }
    }
}
