
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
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
    private List<Book> list;
    
    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
        this.list = new ArrayList<>();
    }
    
    public void start() {
        while (true) {            
            System.out.print("Input the name of the book, empty stops: ");
            String name = scanner.nextLine();
            
            if (name.equals("")) {
                break;
            }
            
            System.out.print("Input the age recommendation: ");
            int age = Integer.valueOf(scanner.nextLine());
            
            this.list.add(new Book(name, age));
        }
        
        System.out.println(this.list.size() + " books in total.");
        System.out.println("Books:");
        this.list.stream().sorted(Comparator.comparing(Book::getAge).thenComparing(Book::getName)).forEach(System.out::println);
    }
}
