
import java.util.ArrayList;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author 11
 */
public class BirdsDatabase {
    private ArrayList<Bird> list;
    
    public BirdsDatabase() {
        this.list = new ArrayList<>();
    }
    
    public void add(Bird bird) {
        this.list.add(bird);
    }
    
    public Bird searchBird(String name) {
        for (Bird bird : list) {
            if (bird.getName().equals(name)) {
                return bird;
            }
        }
        return null;
    }
    
    public void printAll() {
        for (Bird bird : list) {
            System.out.println(bird);
        }
    }
}
