
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author 11
 */
public class Hand implements Comparable<Hand>{
    private List<Card> list;
    
    public Hand() {
        this.list = new ArrayList<>();
    }
    
    public void add(Card card) {
        this.list.add(card);
    }
    
    public void print() {
        Iterator<Card> iterator = this.list.iterator();
        while (iterator.hasNext()) {            
            System.out.println(iterator.next());
        }
    }
    
    public void sort() {
        Collections.sort(list);
    }

    @Override
    public int compareTo(Hand hand) {
        int value1 = 0;
        int value2 = 0;
        for (Card card : list) {
            value1 += card.getValue();
        }
        for (Card card : hand.list) {
            value2 += card.getValue();
        }
        return value1 - value2;
    }
    
    public void sortBySuit() {
        Collections.sort(this.list, new BySuitInValueOrder());
    }
}
