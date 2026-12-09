
/**
 * Décrivez votre classe CookedRecipe ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class CookedRecipe extends Recipe
{
    private double cookingTime;
    private double cookingTemperature;
    private boolean cooked;

    /**
     * Constructeur d'objets de classe CookedRecipe
     */
    public CookedRecipe(String nameOfRecipe, String description, double rating, int servings, String steps)
    {
        super(nameOfRecipe, description, rating, servings, steps);

        this.cookingTemperature = cookingTemperature;
        this.cookingTime = cookingTime;
    }

    public boolean isCooked(){
        // cooked = dshgdjsdf
        if(cooked){
            return true;
        }
        return false;
    }

    public void displayInfo(){//prints details of this type 
        System.out.println("Recipe: " + nameOfRecipe);
        System.out.println("Cooking Time: " + cookingTime + " minutes" );
        System.out.println("Cooking Temperature: " + cookingTemperature + "celsius" );

    }
}