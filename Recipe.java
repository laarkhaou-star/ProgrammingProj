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

    /**
     * Constructor for objects of class Recipes
     */
    public Recipe(String nameOfRecipe, String tag, double rating, int servings, String steps)
    {   
        ingredients = new ArrayList<>();
        this.nameOfRecipe = nameOfRecipe;
        this.tag = tag;
        this.rating = rating;
        this.servings = servings;
        this.steps = steps;
        
       
    }

    public void rateRecipe(double rate)
    {
        //get rating and set it, make sure its not negative and make sure it is = or below 5
        //then rating = double newrating+ rating / 2 (get the average of both)
        if((rate >= 0)&&(rate<=5)){
            rating = (rating + rate)/2; //doing the average of the ratings
            System.out.println("New average rating : " + rating);
        }
        else
        {
            System.out.println("Invalid rating. Enter a number from 0 to 5");
        }// the check for validity of the rating
    }

    public void printRecipeDetails()
    {
        //if(nameOfRecipe.equals(nameOfRecipe)){
        System.out.println("Name : " + nameOfRecipe);
        System.out.println("Tag : " + tag);
        System.out.println("Rating : " + rating);
        System.out.println("Servings : " + servings);    
        System.out.println("Steps : " + steps);
        System.out.println("Ingredients : ");
        for (int i = 0; i < ingredients.size(); i++) //for each ingredient element
        {
            System.out.println(ingredients.get(i));
            //displays as string cuz we have a toString method in Ingredients class
            //that knows to display the infos as string
        }
    }
        // for (Recipe r : recipes){
        // r.displayInfo(); //added this to be able to get the displayInfo method from the subclasses but don't know how to make it work

    public void scaledRecipe(int newServings)
    {
        // taking the quantity variable value, dividing it by the amounts of serving
        // and multiplying it by desired amount of servings
        if (newServings <= 0)
        {
            System.out.println("Invalid number of servings");
        }
        else
        {
            for (int i = 0; i < ingredients.size(); i++)
            {                    //gets current ingredient, gets quantity
                double newQuantity = (ingredients.get(i).getQuantity()/servings)*newServings;
                System.out.println(newQuantity + " " + ingredients.get(i).getUnit() + " " + ingredients.get(i).getName());
                //prints the new quantity w the unit and the name of ingredient
            }
        
            System.out.println("Original servings " + servings);
            System.out.println("New servings : " + newServings);
        }
    }
    
    public void addIngredient(Ingredients ingredient)
    {
        ingredients.add(ingredient); //needs an ingredient object and then when 
        //this method is called, it adds the ingredient object to the recipes ingred list
    }
    
    public String toString(){
        return "Recipe name : " + nameOfRecipe;
    }
    
    public boolean equals(Recipe other)
    {
        return nameOfRecipe.equals(other.nameOfRecipe);
    } // compares 2 recipes by their names to check if theyre the same recipe
}
