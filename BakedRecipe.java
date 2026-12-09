
/**
 * Write a description of class BakedRecipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BakedRecipe extends Recipe
{
    private double bakingTemperature; // changed bake to baking because it is the same thing as cook to cooking
    private int bakingTime; // i think it will be dificult to put double as baking time
    private boolean isBaked;
    //public BakedRecipe(String name, int servings)
    
        //super(name, servings);

        //this.bakingTemperature = bakingTemperature;
       // this.bakingTime = bakingTime;

    public BakedRecipe(String nameOfRecipe, String description, double rating, int servings, String steps) // i was able to fix the compiling error atleast for the baked recipes 
    // 
    
    {  
        super(nameOfRecipe, description, rating, servings, steps);

        this.bakingTemperature = bakingTemperature;
        this.bakingTime = bakingTime;
    }
    
    public double getBakingTemperature()
    {
        return bakingTemperature;
    }
    public boolean isBaked(){//checks if the recipe is baked
        // baked = agsrhyhs
        return true;
        } 
         public void displayInfo(){//prints this recipe type details
        System.out.println("Recipe: " + nameOfRecipe);
        System.out.println("Bakinging Time: " + bakingTime + "minutes" );
        System.out.println("Bakinging Temperature: " + bakingTemperature + " celcius" );

    }
        
    }