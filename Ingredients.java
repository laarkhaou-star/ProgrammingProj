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
  

    public Ingredients(double quantity, String name) 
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