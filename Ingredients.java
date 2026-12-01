import java.util.HashMap;

/**
 * Write a description of class Ingredients here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Ingredients
{
    private String nameOfIngredient;
    private double quantity;
    private int unit;

    public Ingredients(String name, double quantity, int unit) // we dont know how to use hashmap so i am proposing this code after the hashmap code. i still saved the hashmap code
    {
        HashMap<String, Double> ingredients = new HashMap<>();
        ingredients.put(nameOfIngredient, quantity);//not sure if this would put the info in the hashmap though
        
        nameOfIngredient = name;
        this.quantity = quantity;
        this.unit = unit;

    }
    public void scaledRecipe()
    {
        
    }
}