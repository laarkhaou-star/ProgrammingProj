import java.util.Scanner;

/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
    public static void main(String[] args)
    {
       Scanner input = new Scanner(System.in); // to create scanner
       RecipeBook book = new RecipeBook(); 
       
       int choice = -1; //because 0 is an option
       
       while (choice != 9) //cuz 9 is the exit option
       {
           System.out.println(" "); //skip a line
           System.out.println("Recipe Book");
           System.out.println(" ");//skip line
           System.out.println("0. Print book details");
           System.out.println("1. List all recipes");
           System.out.println("2. List recipes by tag");
           System.out.println("3. Search recipe by name");
           System.out.println("4. Show top-rated recipes");
           System.out.println("5. Print recipe details");
           System.out.println("6. Rate a recipe");
           System.out.println("7. Add a new recipe");
           System.out.println("8. Scale a recipe");
           System.out.println("9. Exit"); 
           
           System.out.println(" "); //skip line
           System.out.println("Enter your choice : ");
           choice = input.nextInt(); //
           input.nextLine(); //
           
           if (choice == 0)
           {
               book.printBookDetails();
           }
           else if (choice == 1)
           {
               book.listRecipes();
           }
           else if (choice == 2)
           {
               book.listTags(); //show options
               
               System.out.println("Enter a tag : ");
               String tag = input.nextLine();
               book.listByTag(tag);
           }
           else if (choice == 3)
           {
               System.out.println("Enter recipe name : ");
               String nameOfRecipe = input.nextLine();
               book.searchRecipeByName(nameOfRecipe);
           }
           else if (choice == 4)
           {
               book.topRated();
           }
           else if (choice == 5)
           {
               System.out.println("Available recipes : ");
               book.listRecipes(); //list the options
               
               System.out.println("Enter recipe name : ");
               String nameOfRecipe = input.nextLine();
               book.searchRecipeByName(nameOfRecipe);
           }
           else if (choice == 6)
           {
               System.out.println("Available recipes : ");
               book.listRecipes(); //see all options to rate
               
               System.out.println("Enter recipe name : ");
               String name = input.nextLine();
               
               System.out.println("Enter rating (0 to 5) : ");
               double rate = input.nextDouble();
               input.nextLine(); // makes sure the input and the enter is processed
               book.rateRecipe(name,rate);
           }
           else if (choice==7)
           {
               System.out.println("Enter recipe name : ");
               String name = input.nextLine();
               
               System.out.println("Enter recipe tag : ");
               String tag = input.nextLine();
               
               System.out.println("Enter rating : ");
               double rating = input.nextDouble();
               
               System.out.println("Enter number of servings : ");
               int servings = input.nextInt();
               
               System.out.println("Enter recipe steps : ");
               String steps = input.nextLine();
               
               Recipe newRecipe = new Recipe(name, tag, rating, servings, steps);
               book.addRecipe(newRecipe);
           }
           else if (choice==8)
           {
               System.out.println("Available recipes : ");
               book.listRecipes(); //list the options
               
               System.out.println("Enter recipe name : ");
               String name = input.nextLine();
               
               System.out.println("Enter a new number of servings : ");
               int newServings = input.nextInt();
               
               book.scaleRecipe(name, newServings);
           }
           else if (choice == 9)
           {
               System.out.println("Goodbye");
               System.out.println(" "); // skip line
           }
           else //when choice doesnt match w options
           {
               System.out.println("Invalid choice. Try again.");
           }
       }
    }
}