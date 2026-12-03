
/**
 * Write a description of class BakedRecipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BakedRecipe extends Recipe
{
    private double bakingTemperature; // changed bake to baking because it is the same thing as cook to cooking
    private double bakingTime;
    private boolean isBaked;
    public BakedRecipe(String name, int servings, int bakingTime)
    {
        

    }
    
    public void sampleMethod()
    {

    }
    public boolean isBaked(){//checks if the recipe is baked
        // baked = agsrhyhs
        if(isBaked){
            return true;
        } else {
            return false;
        }
        
    }
}