import java.util.ArrayList;

/**
 * Write a description of class Recipes here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Recipe
{

    protected ArrayList<Ingredients> ingredients;
    public String nameOfRecipe;
    // private String typeOfRecipe;  --> we added types of recipes as separate subclasses of the recipe class, so we dont need this one anymore
    // private String ingredients;   --> ingredients wont be a field, it will be its own class, smt abt hashmap or idk
    public String tag;
    public double rating; //changed from int to double
    public int servings;
    public String steps;
    protected String description; // added a description to describe the recipes 
    // had to put that so that atleast the bakedrecipe class compiles

    /**
     * Constructor for objects of class Recipes
     */
    public Recipe(String nameOfRecipe, String tag, double rating, int servings, String steps)
    {   
        //ingredients = new ArrayList<>(); //come back
        this.nameOfRecipe = nameOfRecipe;
        this.tag = tag;
        this.rating = rating;
        this.servings = servings;
        this.steps = steps;
        
       
    }

    public void rateRecipe(int rate)
    {
        //get rating and set it, make sure its not negative and make sure it is = or below 5
        //then rating = double newrating+ rating / 2 (get the average of both)
        if((rate < 0)||(rate>5)){
            System.out.println("Invalid rating");
        }// the check for validity of the rating
    }

    public void printRecipeDetails()
    {
        //if(nameOfRecipe.equals(nameOfRecipe)){
            System.out.println( nameOfRecipe );
            

        }
        // for (Recipe r : recipes){
        // r.displayInfo(); //added this to be able to get the displayInfo method from the subclasses but don't know how to make it work

    public void scaledRecipe()
    {

        // taking the quantity variable value, dividing it by the amounts of serving
        // and multiplying it by desired amount of servings
    }
    
    public String toString(){
        return "Recipe name : " + nameOfRecipe +  "Tags : " + tag;
    }
}

