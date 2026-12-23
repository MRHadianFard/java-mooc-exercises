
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
public class Box implements Packable {
    private ArrayList<Packable> list;
    private double capacity;
    
    public Box(double capacity) {
        this.capacity = capacity;
        this.list = new ArrayList<>();
    }
    
    public void add(Packable packable) {
        double weight = this.weight();
        if (packable.weight() + weight <= this.capacity) {
            this.list.add(packable);
        }
    }

    @Override
    public double weight() {
        double weight = 0;
        for (Packable packable1 : list) {
            weight += packable1.weight();
        }
        return weight;
    }

    @Override
    public String toString() {
        return "Box: " + this.list.size() + " items, total weight " + this.weight() + " kg";
    }
    
    
}
