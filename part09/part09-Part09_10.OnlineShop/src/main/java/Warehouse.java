
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author 11
 */
public class Warehouse {

    private Map<String, Integer> namePriceList;
    private Map<String, Integer> nameStockList;

    public Warehouse() {
        this.namePriceList = new HashMap<>();
        this.nameStockList = new HashMap<>();
    }

    public void addProduct(String product, int price, int stock) {
        this.namePriceList.putIfAbsent(product, price);
        this.nameStockList.putIfAbsent(product, stock);
    }
    
    public int price(String product) {
        return this.namePriceList.getOrDefault(product, -99);
    }
    
    public int stock(String product) {
        return this.nameStockList.getOrDefault(product, 0);
    }
    
    public boolean take(String product) {
        if (this.nameStockList.getOrDefault(product, 0) > 0) {
            int newStock = this.nameStockList.get(product);
            this.nameStockList.put(product, --newStock);
            return true;
        }
        return false;
    }
    
    public Set<String> products() {
        return this.namePriceList.keySet();
    }
}
