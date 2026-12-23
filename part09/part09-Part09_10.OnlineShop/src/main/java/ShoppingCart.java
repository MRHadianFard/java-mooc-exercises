
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author 11
 */
public class ShoppingCart {

    private List<Item> list;

    public ShoppingCart() {
        this.list = new ArrayList<>();
    }

    public void add(String product, int price) {
        Item item = new Item(product, 1, price);
        if (this.list.contains(item)) {
            for (Item i : list) {
                if (i.equals(item)) {
                    i.increaseQuantity();
                }
            }
        } else {
            this.list.add(new Item(product, 1, price));
        }
    }
    
    public int price() {
        int sum = 0;
        for (Item item : list) {
            sum += item.price();
        }
        return sum;
    }
    
    public void print() {
        for (Item item : list) {
            System.out.println(item);
        }
    }
}
