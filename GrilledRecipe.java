
/**
 * Décrivez votre classe GrilledRecipe ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class GrilledRecipe extends Recipe
{
    private double grillingTime;
    private double grillingTemperature;
    private boolean grilled;

    /**
     * Constructeur d'objets de classe CookedRecipe
     */
    public GrilledRecipe(String nameOfRecipe, String description, double rating, int servings, String steps)
    {
        super(nameOfRecipe, description, rating, servings, steps);

        this.grillingTemperature = grillingTemperature;
        this.grillingTime = grillingTime;
    }

    public boolean isGrilled(){
        // cooked = dshgdjsdf
        if(grilled){
            return true;
        }
        return false;
    }

    public void displayInfo()
    {
        //prints details of this type 
   
    }
}