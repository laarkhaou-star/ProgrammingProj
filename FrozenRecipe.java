
/**
 * Write a description of class FrozenRecipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FrozenRecipe extends Recipe
{
    private double freezingTemperature;
    private double freezingTime;
    private boolean frozen;
    public FrozenRecipe(String nameOfRecipe, String description, double rating, int servings, String steps)

    {
        super(nameOfRecipe, description, rating, servings, steps);
        this.freezingTemperature = freezingTemperature;
        this.freezingTime = freezingTime;

    }

    public boolean isFrozen(){
        // frozen = hsgav
        return true;
    }

    public void displayInfo(){//prints details of this type 
        System.out.println("Recipe: " + nameOfRecipe);
        System.out.println("Freezing Time: " + freezingTime + " minutes" );
        System.out.println("Freezing Temperature: " + freezingTemperature + "celsius");

    }
}