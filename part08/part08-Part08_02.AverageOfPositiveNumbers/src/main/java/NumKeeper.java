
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
public class NumKeeper {
    private ArrayList<Integer> list;
    
    public NumKeeper() {
        this.list = new ArrayList<>();
    }
    
    public void add(int num) {
        this.list.add(num);
    }
    
    public int sum() {
        int sum = 0;
        for (Integer integer : list) {
            sum += integer;
        }
        return sum;
    }
    
    public double avrage() {
        if (this.list.isEmpty()) {
            return 0;
        }
        return 1.0 * this.sum() / this.list.size();
    }
}
