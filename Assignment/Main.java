import java.util.Scanner;

/*
Name:KOENA ADOLF MAKGOBOKWANE
Student number:25049174
 */
//Main entry point class that manages program loop execution
public class Main 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        Products inventory = new Products();

        System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.println("**************************************");

        int activeState = inventory.exitApplication();

        // Loop runs as long as activeState equals 1
        while (activeState == 1) 
        {
            inventory.displayMenu();
            activeState = inventory.exitApplication();
        }
        input.close();
    }
}