// Restaurant Tip Calculator
//Name: Bhoomi Patel
//Date: Oct 1

import java.util.Scanner;

public class TipCalculator 
{
    public static void main(String[] args) 
    {

        //Scanner for input
        Scanner console = new Scanner(System.in); 


        //Bill as string
        System.out.print("Enter the bill amount: ");
        String billInput = console.nextLine();   
        

        // Tip % as string

        System.out.print("Enter the tip percentage: ");
        String tipInput = console.nextLine();   


        // Convert to double value
        double billAmount = Double.parseDouble(billInput); 
        double tipPercentage = Double.parseDouble(tipInput);


        // Tip calculator
        double tipAmount = billAmount * (tipPercentage / 100); 

        // Total calculator
        double totalAmount = billAmount + tipAmount;          
        

        // Print results
        System.out.printf("Bill Amount: $%.2f%n", billAmount);
        System.out.printf("Tip Percentage: %.0f%%%n", tipPercentage);
        System.out.printf("Tip Amount: $%.2f%n", tipAmount);
        System.out.printf("Total Amount: $%.2f%n", totalAmount);

       
    }
}
