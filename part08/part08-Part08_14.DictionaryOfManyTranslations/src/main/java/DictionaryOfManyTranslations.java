
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author 11
 */
public class DictionaryOfManyTranslations {
    private HashMap<String, ArrayList<String>> list;
    
    public DictionaryOfManyTranslations() {
        this.list = new HashMap<>();
    }
    
    public void add(String word, String translation) {
        this.list.putIfAbsent(word, new ArrayList<>());
        this.list.get(word).add(translation);
    }
    
    public ArrayList<String> translate(String word) {
        return this.list.getOrDefault(word, new ArrayList<>());
    }
    
    public void remove(String word) {
        this.list.remove(word);
    }
}
