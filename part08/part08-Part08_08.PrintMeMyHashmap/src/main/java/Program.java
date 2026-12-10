
import java.util.HashMap;

public class Program {

    public static void main(String[] args) {
        // Test your program here!
    }
    
    public static void printKeys(HashMap<String,String> hashmap) {
        
        for (String object : hashmap.keySet()) {
            System.out.println(object);
        }
        
    }

    public static void printKeysWhere(HashMap<String,String> hashmap, String text) {
        
        for (String object : hashmap.keySet()) {
            if (object.contains(text)) {
                System.out.println(object);
            }
        }
        
    }
    
    public static void printValuesOfKeysWhere(HashMap<String,String> hashmap, String text) {
        
        for (String object : hashmap.keySet()) {
            if (object.contains(text)) {
                System.out.println(hashmap.get(object));
            }
        }
        
    }
}
