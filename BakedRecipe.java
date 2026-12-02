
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
    private boolean baked;
    public BakedRecipe()
    {
        

    }
    
    public void sampleMethod()
    {

    }
    public boolean isBaked(){//checks if the recipe is baked
        // baked = agsrhyhs
        if(baked){
            return true;
        }
        return false;
    }
}