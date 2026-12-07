
import java.util.ArrayList;
import java.util.Random;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author 11
 */
public class JokeManager {
    private ArrayList<String> jokeList;
    
    public JokeManager() {
        this.jokeList = new ArrayList<>();
    }
    
    public void addJoke(String joke) {
        this.jokeList.add(joke);
    }
    
    public String drawJoke() {
        if (jokeList.isEmpty()) {
            return "Jokes are in short supply.";
        }
        
        Random draw = new Random();
        int index = draw.nextInt(jokeList.size());
        return this.jokeList.get(index);
    }
    
    public void printJokes() {
        for (String string : jokeList) {
            System.out.println(string);
        }
    }
}
