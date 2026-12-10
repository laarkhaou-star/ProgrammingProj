
/**
 * Write a description of class DrinkRecipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DrinkRecipe extends Recipe
{
    public boolean alcoholic;
    
    public DrinkRecipe(String nameOfRecipe, String description, double rating, int servings, String steps)

    {
        super(nameOfRecipe, description, rating, servings, steps);
       

    }

    public void displayInfo()
    {
        //prints details of this type 
    
    }
}