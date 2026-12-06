/********************************************************************
CSCI 470 - Assignment 2(IngredientAdjuster) - Spring 2026

Programmer: Alexander Cadena
Date Due: February 6, 2026

Purpose:    The purpose of this program is to ouput the needed ingredient 
            measurements to make the desired amount of waffles that the user wants. 
*********************************************************************/
import java.util.Scanner;   // Used for reading user input

public class IngredientAdjuster {
    public static void main(String [] args) {

        //  Create a Scanner object to read input
        Scanner scanner = new Scanner(System.in);

        //  Part 3: Ingredient Adjuster
        System.out.println("3. Ingredient Adjuster\n");

        //  Read number of waffles wanted
        System.out.print("How many waffles do you want? ");
        int wafflesWanted = scanner.nextInt();

        //  Consume the leftover newline character
        scanner.nextLine();

        // Given recipe for 26 waffles
        double cupsOfSugar = 3.0;
        double cupsOfButter = 1.0;
        double cupsOfFlour = 7.0;

        // Ratio per waffle
        double waffleRatio = wafflesWanted / 26.0;
        
        // Calculate needed ingredients based on waffles wanted
        double neededSugar = cupsOfSugar * waffleRatio;     //  Calculate needed sugar
        double neededButter = cupsOfButter * waffleRatio;   //  Calculate needed butter
        double neededFlour = cupsOfFlour * waffleRatio;     //  Calculate needed flour

        //  Display the needed ingredient amounts
        System.out.println("In order to make " + wafflesWanted + " waffles, you need:\n");

        // Print the needed amounts with 2 decimal places
        System.out.printf("\t%.2f cups of sugar\n", neededSugar);
        System.out.printf("\t%.2f cup(s) of butter\n", neededButter);
        System.out.printf("\t%.2f cups of flour\n", neededFlour);
        
        //  Close the scanner object
        scanner.close();
    }
}