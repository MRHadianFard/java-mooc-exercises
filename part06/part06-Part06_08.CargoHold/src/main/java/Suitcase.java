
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
public class Suitcase {
    private ArrayList<Item> items;
    private int maximumWeight;
    
    public Suitcase(int max) {
        this.maximumWeight = max;
        this.items = new ArrayList<>();
    }
    
    public int totalWeight() {
        int weight = 0;
        for (Item item : items) {
            weight += item.getWeight();
        }
        return weight;
    }
    
    public void addItem(Item item) {
        int weight = this.totalWeight();
        if (weight + item.getWeight() <= this.maximumWeight) {
            this.items.add(item);
        }
    }
    
    public void printItems() {
        System.out.println("The suitcase contains the following items:");
        for (Item item : items) {
            System.out.println(item);
        }
    }
    
    public Item heaviestItem() {
        if (this.items.isEmpty()) {
            return null;
        }
        Item heaviest = this.items.get(0);
        for (Item item : items) {
            if (item.getWeight() > heaviest.getWeight()) {
                heaviest = item;
            }
        }
        return heaviest;
    }
    
    public String toString() {
        if (this.items.isEmpty()) {
            return "no items (0 kg)";
        }
        
        if (this.items.size() == 1) {
            return this.items.size() + " item ( " + this.totalWeight() + " kg)"; 
        }
        
        return this.items.size() + " items ( " + this.totalWeight() + " kg)";
    }
}
