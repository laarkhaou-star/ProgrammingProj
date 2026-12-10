
/**
 * Write a description of class Ingredients here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Ingredients
{
    private double quantity;
    private String unit;
    private String name;

    public Ingredients(double quantity, String unit, String name) 
    {
        this.quantity = quantity;
        this.unit = unit;
        this.name = name;
       

    }
    
    public double getQuantity()
    {
        return quantity;
    }
    
    public String getUnit()
    {
        return unit;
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
        return quantity + " " + unit + " " + name;
    }
}