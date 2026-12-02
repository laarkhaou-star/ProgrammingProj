
/**
 * Décrivez votre classe CookedRecipe ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class CookedRecipe extends Recipe
{
    // variables d'instance - remplacez l'exemple qui suit par le vôtre
    private double cookingTime;
    private double cookingTemperature;
    private boolean cooked;
    /**
     * Constructeur d'objets de classe CookedRecipe
     */
    public CookedRecipe()
    {
        
    }
    public boolean isCooked(){
        // cooked = dshgdjsdf
        if(cooked){
            return true;
        }
        return false;
    }
}