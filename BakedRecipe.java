
/**
 * Write a description of class BakedRecipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BakedRecipe extends Recipe
{
    private double bakingTemperature;
    private int bakingTime; // i think it will be dificult to put double as baking time
    //public BakedRecipe(String name, int servings)
    
        //super(name, servings);

        //this.bakingTemperature = bakingTemperature;
       // this.bakingTime = bakingTime;

    public BakedRecipe(String nameOfRecipe, String tag, double rating, int servings, String steps) // i was able to fix the compiling error atleast for the baked recipes
    {  
        super(nameOfRecipe, tag, rating, servings, steps);
        this.bakingTemperature = bakingTemperature;
        this.bakingTime = bakingTime;
    }
    
    public double getBakingTemperature()
    {
        return bakingTemperature;
    }
 
         public void displayInfo(){//prints this recipe type details
        System.out.println("Recipe: " + nameOfRecipe);
        System.out.println("Baking Time: " + bakingTime + "minutes" );
        System.out.println("Baking Temperature: " + bakingTemperature + " celcius" );

    }
        
    }