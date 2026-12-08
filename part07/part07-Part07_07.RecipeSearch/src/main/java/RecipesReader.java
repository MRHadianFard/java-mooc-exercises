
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
public class RecipesReader {

    private ArrayList<Recipes> recipeses;

    public RecipesReader() {
        this.recipeses = new ArrayList<>();
    }

    public ArrayList<Recipes> getArray() {
        return this.recipeses;
    }

    public ArrayList<Recipes> containName(String name) {

        ArrayList<Recipes> result = new ArrayList<>();
        for (Recipes recipese : recipeses) {
            if (recipese.containsName(name)) {
                result.add(recipese);
            }
        }
        return result;
    }

    public ArrayList<Recipes> cookTime(int num) {
        
        ArrayList<Recipes> result = new ArrayList<>();
        for (Recipes recipese : recipeses) {
            if (recipese.cookTime(num)) {
                result.add(recipese);
            }
        }
        return result;
    }
    
     public ArrayList<Recipes> hasIngredient(String name) {

        ArrayList<Recipes> result = new ArrayList<>();
        for (Recipes recipese : recipeses) {
            if (recipese.hasIngredient(name)) {
                result.add(recipese);
            }
        }
        return result;
    }

    public void readFile(String fileName) {
        ArrayList<String> data = new ArrayList<>();
        try ( Scanner scan = new Scanner(Paths.get(fileName))) {

            while (scan.hasNextLine()) {

                String line = scan.nextLine();
                if (line.equals("")) {

                    Recipes recipes = new Recipes(data.get(0), Integer.valueOf(data.get(1)));
                    for (int i = 2; i < data.size(); i++) {

                        recipes.addIngredient(data.get(i));

                    }
                    recipeses.add(recipes);
                    data.clear();
                    continue;

                }
                data.add(line);

            }

            if (!data.isEmpty()) {

                Recipes recipes = new Recipes(data.get(0), Integer.valueOf(data.get(1)));
                for (int i = 2; i < data.size(); i++) {

                    recipes.addIngredient(data.get(i));

                }
                recipeses.add(recipes);

            }

        } catch (Exception e) {
        }
    }
}
