

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

/**
 * The test class RecipeBookTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class RecipeBookTest
{
    public ArrayList<Recipe> recipes = new ArrayList<>();
    /**
     * Default constructor for test class RecipeBookTest
     */
    public RecipeBookTest()
    {
        
    }

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }
    @Test
    public void listRecipes()
    {
        for(int i = 0; i < recipes.size(); i++){
            System.out.println(recipes.get(i));
        }
    }
    @Test
    public void searchRecipes(String name)
    {
        for(int i = 0; i < recipes.size(); i++){
            if(name.equals(recipes.get(i))){
                System.out.println(recipes.get(i));                
            }
            else{
                System.out.println("recipe not found");
            }
        }
    }
    
}