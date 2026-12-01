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
        recipes.add(new Recipe());
        recipes.add(new Recipe());
        recipes.add(new Recipe());
        recipes.add(new Recipe());

        yearOfPublication = 2026;
        nameOfBook = "Cooking";
        nameOfAuthor = "random name";

    }
    public void printBookDetails(){
        System.out.println(nameOfBook);
        System.out.println(nameOfAuthor);
        System.out.println(yearOfPublication );
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public void rating(double rate)
    {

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
        // i put these so that they print the recipes by type but im not sure so its a comment for now
        
    }

    public void addRecipe(String name) // not sure abt this one
    {
     
    }
    public void topRated() // not sure how it works yet
    {

    }
    public void searchRecipes(String name)
    {
        for(int i = 0; i < recipes.size(); i++){
            if(name.equals(recipes)){
                System.out.println(name);                
            }
        }
    }
}