/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author 11
 */
public class Container {

    private int container;

    public Container() {
        this.container = 0;
    }
    
    public int contains() {
        return this.container;
    }

    public void add(int value) {
        if (value < 0) {
            return;
        }

        int amount = Math.min(value, 100 - this.container);

        this.container += amount;
    }

    public void remove(int value) {
        if (value < 0) {
            return;
        }

        int amount = Math.min(value, this.container);

        this.container -= amount;
    }
    
    public String toString() {
        return this.container + "/100";
    }
}
