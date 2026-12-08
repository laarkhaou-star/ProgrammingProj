

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class RecipeTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class RecipeTest
{
    /**
     * Default constructor for test class RecipeTest
     */
    public RecipeTest()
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
    public void testRating()
    {
        Recipe recipe1 = new Recipe("Cake", "dessert", 5, 10, "gfsdgfjgasdfgjsdfgjh");
        
        recipe1.printRecipeDetails();
        recipe1.printRecipeDetails();
    }
    @Test
     public void rateRecipe(int rate)
    {
        //get rating and set it, make sure its not negative and make sure it is = or below 5
        //then rating = double newrating+ rating / 2 (get the average of both)
        if((rate < 0)||(rate>5)){
            System.out.println("Invalid rating");
        }// the check for validity of the rating
    }
}
