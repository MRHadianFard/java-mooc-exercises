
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
    private Grades grades;
    
    public UserInterFace(Scanner scanner, Grades grades) {
        this.scanner = scanner;
        this.grades = grades;
    }
    
    public void start() {
        System.out.println("Enter point totals, -1 stops:");
        while(true) {
            
            int point = Integer.valueOf(scanner.nextLine());
            
            if (point == -1) {
                break;
            }
            
            if (point >= 0 && point <= 100) {
                grades.add(point);
            }
        }
        
        System.out.println("Point average (all): " + this.grades.avrage());
        
        if (this.grades.passingAvrage() == 0) {
            System.out.println("Point average (passing): -");
        } else {
            System.out.println("Point average (passing): " + this.grades.passingAvrage());
        }
        
        if (this.grades.passPercentage() == 0) {
            System.out.println("Pass percentage: 0.0");
        } else {
            System.out.println("Pass percentage: " + this.grades.passPercentage());
        }
        
//        System.out.println("5: " + this.grades.printStart(this.grades.star5()));
//        System.out.println("4: " + this.grades.printStart(this.grades.star4()));
//        System.out.println("3: " + this.grades.printStart(this.grades.star3()));
//        System.out.println("2: " + this.grades.printStart(this.grades.star2()));
//        System.out.println("1: " + this.grades.printStart(this.grades.star1()));
//        System.out.println("0: " + this.grades.printStart(this.grades.star0()));

        int[] stars = this.grades.star();

        System.out.println("5: " + this.grades.printStart(stars[5]));
        System.out.println("4: " + this.grades.printStart(stars[4]));
        System.out.println("3: " + this.grades.printStart(stars[3]));
        System.out.println("2: " + this.grades.printStart(stars[2]));
        System.out.println("1: " + this.grades.printStart(stars[1]));
        System.out.println("0: " + this.grades.printStart(stars[0]));
    }
}
