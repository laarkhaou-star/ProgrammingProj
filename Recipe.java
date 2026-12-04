import java.util.ArrayList;

/**
 * Write a description of class Recipes here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Recipe
{
    private ArrayList<Ingredients> ingredients;
    public String nameOfRecipe;
    // private String typeOfRecipe;  --> we added types of recipes as separate subclasses of the recipe class, so we dont need this one anymore
    // private String ingredients;   --> ingredients wont be a field, it will be its own class, smt abt hashmap or idk
    public String tag;
    public double rating; //changed from int to double
    public int servings;
    public String steps;
    private String description; // added a description to describe the recipes 
    // had to put that so that atleast the bakedrecipe class complie

    
    /**
     * Constructor for objects of class Recipes
     */
    public Recipe(String nameOfRecipe, String tag, double rating, int servings, String steps)
    {   
      ingredients = new ArrayList<>(); //come back
      this.nameOfRecipe = nameOfRecipe;
      this.tag = tag;
      this.rating = rating;
      this.servings = servings;
      this.steps = steps;
      
    }
    public void rateRecipe()
    {
        //get rating and set it, make sure its not negative and make sure it is = or below 5
        //then rating = double newrating+ rating / 2 (get the average of both)
        
    }
    public void printRecipeDetails()
    {
      //if(nameOfRecipe.equals(name)){
         // System.out.println( Ingredients.class);}
         
    }
    public void addRecipe(String name) // not sure abt this one
    {
        

    }
    public void scaledRecipe()
    {
        // taking the quantity variable value, dividing it by the amounts of serving
        // and multiplying it by desired amount of servings
    }
}
