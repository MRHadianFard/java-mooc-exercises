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

    public void add(int amount) {
        if (amount < 0) {
            return;
        }
        if (this.container + amount > 100) {
            this.container = 100;
            return;
        }
        this.container += amount;
    }

    public void remove(int value) {
        if (value < 0) {
            return;
        }
        if (value > this.container) {
            this.container = 0;
            return;
        }
        this.container -= value;
    }
    
    public String toString(){
        return this.contains() + "/100";
    }
}
