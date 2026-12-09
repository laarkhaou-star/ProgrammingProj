import java.util.ArrayList;

/**
 * Write a description of class RecipeBook here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RecipeBook 
{
    public ArrayList<Recipe> recipes; 

    private int yearOfPublication;
    private String nameOfBook;
    private String nameOfAuthor;

    /**
     * Constructor for objects of class RecipeBook
     */
    public RecipeBook()

    {
        recipes = new ArrayList<>();
        
        yearOfPublication = 2026;
        nameOfBook = "Cool Cook Book";
        nameOfAuthor = "Bob Bob";

        //put some recipes but they don't get printed it just puts Recipe@5812afbc for some reason. 
        recipes.add(new Recipe("Salad", "side", 3.0 , 2, "1.get vegetables "+"2. cut vegetables "+"3. add seasoning"));
        recipes.add(new Recipe("Cake", " desserts", 4.3, 5," 1.get ingredients " + "2. mix ingredients ")); 
        recipes.add(new Recipe("Fries", " salty", 3.2, 5," 1.vkfpo" + "2. karfoi")); 
        recipes.add(new Recipe("Chicken", " lunch", 5.0, 5," 1.vkfpo" + "2. karfoi")); 
        recipes.add(new Recipe("Popsicle", " desserts", 4.7, 5," 1.vkfpo" + "2. karfoi")); 
        recipes.add(new Recipe("Muffin", " desserts", 3.6, 5," 1.vkfpo" + "2.  karfoi")); 
    }

    public void main(){//Don't know what to add to the menu or if this is enough.,.
        System.out.println("Welcome to the book!");
        printBookDetails();
        System.out.println("To see recipes click listRecipes");

        System.out.println("To search a recipe click searchRecipes");
    }

    public void printBookDetails(){
        System.out.println(nameOfBook);
        System.out.println(nameOfAuthor);
        System.out.println(yearOfPublication);
    }

    public void listRecipes()
    {
        for(int i = 0; i < recipes.size(); i++){
            System.out.println(recipes.get(i));
        }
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
    
    public void searchRecipeByName(String nameOfRecipe)
    {
        for(int i = 0; i < recipes.size(); i++){
            if(nameOfRecipe.equals(recipes.get(i))){
                System.out.println(recipes.get(i));                
            }
            else{
                System.out.println("Recipe not found");
            }
            // we should change this because since the recipe not found thing is inside the loop,
            // it prints it out 5 times, for each recipe. it should only print it once, after its
            // checked all indexes and made sure none of them contain what we<re looking for
        }
    }

    public void addRecipe(String nameOfRecipe) // not sure abt this one// put it in recipebook cause it has the array
    {

    }
}