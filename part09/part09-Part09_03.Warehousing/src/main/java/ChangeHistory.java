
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
public class ChangeHistory {
    private ArrayList<Double> list;
    
    public ChangeHistory() {
        this.list = new ArrayList<>();
    }
    
    public void add(double status) {
        this.list.add(status);
    }
    
    public void clear() {
        this.list.clear();
    }
    
    public double maxValue() {
        if (this.list.isEmpty()) {
            return 0;
        }
        double max = this.list.get(0);
        for (Double double1 : list) {
            if (double1 > max) {
                max = double1;
            }
        }
        return max;
    }
    
    public double minValue() {
        if (this.list.isEmpty()) {
            return 0;
        }
        double min = this.list.get(0);
        for (Double double1 : list) {
            if (double1 < min) {
                min = double1;
            }
        }
        return min;
    }
    
    public double average() {
        if (this.list.isEmpty()) {
            return 0;
        }
        double sum = 0.0;
        for (Double double1 : list) {
            sum += double1;
        }
        return sum / this.list.size();
    }
    
    public String toString() {
        return this.list.toString();
    }
}
