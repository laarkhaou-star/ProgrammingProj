import java.util.ArrayList;

/**
 * Write a description of class RecipeBook here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RecipeBook 
{
    public ArrayList<Recipe> recipes = new ArrayList<>();
    private int yearOfPublication;
    private String nameOfBook;
    private String nameOfAuthor;

    /**
     * Constructor for objects of class RecipeBook
     */
    public RecipeBook()
    {
        recipes.add(new Recipe("Salad", "side", 3, 2, "1. nanana"+"2. nanana"+"3. nanana"));
        recipes.add(new Recipe("Cake", " desserts", 3, 5," 1.vkfpo" + "2. karfoi")); 
        //still need to attribute actual values to each argument hererecipes.add(new Recipe());
        
        yearOfPublication = 2026;
        nameOfBook = "Cooking";
        nameOfAuthor = "random name";

    }

    public void printBookDetails(){
        System.out.println(nameOfBook);
        System.out.println(nameOfAuthor);
        System.out.println(yearOfPublication );
    }

    public void listRecipes()
    {
        System.out.println(recipes);
    }

    public void listByType() //come back not sure if needed or how it works
    {
        //System.out.println("Fried recipes " + FriedRecipe.class);
        //System.out.println("Cooked recipes " + CookedRecipe.class);
        //System.out.println("Frozen recipes " + FrozenRecipe.class);
        //System.out.println("Baked recipes " + BakedRecipe.class);
        // I put these so that they print the recipes by type but im not sure 
        //if its supposed to be here or in recipe class
    }

    public void topRated() // not sure how it works yet
    {
        // bubble sorting ratings to, input the rating of each recipe
        // to rank from all 5 star recipes, all 4 star recipes, nanana

    }

    public void searchRecipes(String name)
    {
        for(int i = 0; i < recipes.size(); i++){
            if(name.equals(recipes)){
                System.out.println(name);                
            }
        }
    }
     public void addRecipe(String name) // not sure abt this one// put it in recipebook cause it has the array
    {
        

    }
}