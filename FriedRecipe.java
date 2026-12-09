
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
    public FriedRecipe(String nameOfRecipe, String description, double rating, int servings, String steps)

    {
        super(nameOfRecipe, description, rating, servings, steps);
        this.fryingTemperature = fryingTemperature;
        this.fryingTime = fryingTime;
    }//did the same thing anothan did in bakedrecipe class to make the subclasses compile

    public boolean isDeepFried(){
        // deepFried = dsgg
        if(deepFried){
            return true;
        } else {
            return false;
        }
    }

    public void displayInfo(){//prints details of this type
        System.out.println("Recipe: " + nameOfRecipe);
        System.out.println("Frying Time: " + fryingTime + " minutes" );
        System.out.println("Frying Temperature: " + fryingTemperature + "celcius" );

    }
}