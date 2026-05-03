// lab 11 : Movie Ticket Price Program
// Name: Bhoomi Patel
// Date: October 22, 2025
// the price of a movie ticket based on age using if, else if, and else statements.
//  Asks the user for their age and determines


import java.util.Scanner;

public class MovieTicket 
{
    public static void main(String[] args) 
    {
        // Create Scanner object 
        Scanner input = new Scanner(System.in);

        // Prompt the user to enter their age
        System.out.print("Enter your age: ");
        int age = input.nextInt();

        // Declare a variable for ticket price
        int ticketPrice;

        // Determine ticket price using if-else logic
        if (age < 12) 
        {
            ticketPrice = 5;
        } else if (age >= 65) 
        {
            ticketPrice = 8;
        } else 
        {
            ticketPrice = 10;
        }

        // Display a clear output
        System.out.println("Age: " + age);
        System.out.println("Ticket Cost: $" + ticketPrice);

        
    }
}
