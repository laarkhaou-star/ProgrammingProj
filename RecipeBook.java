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
        nameOfBook = "Cool CookBook";
        nameOfAuthor = "Bobby Bob";

        recipes.add(new Recipe("Salad", "side", 3.0 , 2, "1.get vegetables "+"2. cut vegetables "+"3. add seasoning"));
        recipes.add(new Recipe("Cake", "desserts", 4.3, 5," 1.get ingredients " + "2. mix ingredients ")); 
        recipes.add(new Recipe("Fries", "salty", 3.2, 5," 1.smt1" + "2. smt2")); 
        recipes.add(new Recipe("Chicken", "lunch", 5.0, 5," 1.smt11" + "2. smt12")); 
        recipes.add(new Recipe("Popsicle", "desserts", 4.7, 5," 1.another1" + "2. another2")); 
        recipes.add(new Recipe("Muffin", "desserts", 3.6, 5," 1.sample1" + "2.  sample2")); 
        
        // adding ingredients into recipes 
        recipes.get(1).addIngredient(new Ingredients(200, "g", "Flour")); //no need for space
        //before the name or after unit because print in scaledRecipe in Recipe class, already puts a space
        recipes.get(1).addIngredient(new Ingredients(100, "g", "Sugar"));
        recipes.get(1).addIngredient(new Ingredients(2, "units", "Eggs"));
    }

    public void main(){//not functional for now, to remove
    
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
        for(int i = 0; i < recipes.size(); i++)
        {
            System.out.println(recipes.get(i));
        }
    }

    public void listByTag(String tag) //come back, was going to do list by type, but for now
    //ill just list by tag since its a field, easier for now, just to make things functional
    //(to change later)
    {
        for (int i = 0; i < recipes.size(); i++)
        {
            if (recipes.get(i).tag.equalsIgnoreCase(tag))
            {
                System.out.println(recipes.get(i));
            } //checks all recipes and if tag matches w user input, print out the recipe
        }
    }
    
    public void listTags() //to show tag options when listing by desired tag
    {
        System.out.println("Available tags:");
        System.out.println("side");
        System.out.println("desserts");
        System.out.println("salty");
        System.out.println("lunch");
    }

    public void topRated()
    {
        // to show all recipes w 4 to 5 stars
        for (int i = 0; i < recipes.size(); i++)
        {
            if (recipes.get(i).rating >= 4)
            {
                System.out.println(recipes.get(i).nameOfRecipe + " (Rating : " + recipes.get(i).rating + ")");
            }
        }
    }
    
    public void rateRecipe(String name, double rate)
    {
        boolean found = false;
        
        for (int i = 0; i < recipes.size(); i++)
        {
            if (recipes.get(i).nameOfRecipe.equalsIgnoreCase(name))
            {
                recipes.get(i).rateRecipe(rate);
                found = true;
                return; // end of method
            }
        }
        if (found == false)
        {
            System.out.println("Recipe not found");
        }
    }
    
    public void searchRecipeByName(String nameOfRecipe)
    {
        boolean found = false; //new variable to counter the problem in the comment below
        
        for(int i = 0; i < recipes.size(); i++)
        {
            // checks if the name of recipe at index i matches w the name entered
            // ignores case so that if SALAD or salad or other forms are entered, it works
            if(recipes.get(i).nameOfRecipe.equalsIgnoreCase(nameOfRecipe))
            {
                recipes.get(i).printRecipeDetails();
                found = true;
            }
        }
        if (!found)
        {
            System.out.println("Recipe not found");
        }
    }

    public void addRecipe(Recipe recipe) // cuz the input is a recipe object
    {
        for (int i = 0; i < recipes.size(); i++)
        {
            if (recipes.get(i).equals(recipe))
            {
                System.out.println("Recipe already exists!");
                return; //to stop the method
            }
        }
        
        recipes.add(recipe);
        System.out.println("New recipe added!");
    }
    
    public void scaleRecipe(String name, int newServings)
    {
        for (int i = 0; i < recipes.size(); i++)
        {
            if (recipes.get(i).nameOfRecipe.equalsIgnoreCase(name))
            {
                recipes.get(i).scaledRecipe(newServings);
                return;
            }
        }
        System.out.println("Recipe not found");
    }
}