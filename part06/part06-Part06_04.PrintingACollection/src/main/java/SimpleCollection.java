
import java.util.ArrayList;

public class SimpleCollection {

    private String name;
    private ArrayList<String> elements;

    public SimpleCollection(String name) {
        this.name = name;
        this.elements = new ArrayList<>();
    }

    public void add(String element) {
        this.elements.add(element);
    }

    public ArrayList<String> getElements() {
        return this.elements;
    }
    
    public String toString() {
        if (this.elements.isEmpty()) {
            return "The collection " + this.name + " is empty.";
        }
        
        int size = this.elements.size();
        
        String elm = "";
        
        for (String element : elements) {
            elm += "\n" + element;
        }
        
        if (size == 1) {
            return "The collection " + this.name + " has " + size + " element:" + elm; 
        }
        
        return "The collection " + this.name + " has " + size + " elements:" + elm;
    }
}
