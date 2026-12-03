import java.util.HashMap;

/**
 * Write a description of class Ingredients here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Ingredients
{
    private String name;
    private double quantity;
  

    public Ingredients(double quantity, String name) // we dont know how to use hashmap so i am proposing this code after the hashmap code. i still saved the hashmap code
    {
        this.quantity = quantity;
        this.name = name;
       

    }
    
    public double getQuantity()
    {
        return quantity;
    }
    
    public String getName()
    {
        return name;
    }
    
    public void setQuantity(double quantity)
    {
        this.quantity = quantity;
    }

    public String toString()
    {
        return quantity + " " + name;
    }
}