
import java.nio.file.Paths;
import java.util.ArrayList;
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
public class Recipes {

    private String name;
    private int cookTime;
    private ArrayList<String> ingredient;

    public Recipes(String name, int cookTime) {
        this.name = name;
        this.cookTime = cookTime;
        this.ingredient = new ArrayList<>();
    }

    public void addIngredient(String ingredient) {
        this.ingredient.add(ingredient);
    }

    public String toString() {
        return this.name + ", cooking time: " + this.cookTime;
    }
    
    public boolean containsName(String name) {
        return this.name.contains(name);
    }
    
    public boolean cookTime(int time) {
        return this.cookTime <= time;
    }
    
    public boolean hasIngredient(String name) {
        return this.ingredient.contains(name);
    }
}
