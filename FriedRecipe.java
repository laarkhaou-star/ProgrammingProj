
/**
 * Write a description of class VegeterianRecipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FriedRecipe extends Recipe
{
    private boolean deepFried;
    private double oilAmount;
    private double fryingTime;
    private double fryingTemperature;
    public FriedRecipe()
    {
        
    }

    public void sampleMethod()
    {
        
    }
    public boolean isDeepFried(){
        if(deepFried){
            return true;
        }
        return false;
    }
}