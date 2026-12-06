
/********************************************************************
CSCI 470 - Assignment 2(WordGame) - Spring 2026

Programmer: Alexander Cadena
Date Due: February 6, 2026

Purpose:    The purpose of this program is to play a word game with a user.
            The program will ask the user to enter information. It will 
            then use the given information to create two stories while
            using the user's input in the appropriate locations.
*********************************************************************/
import java.util.Scanner; // Used for reading user input

public class WordGame {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Part 2: Word Game
        System.out.println("2. Word Game\n");

        // Read a person's name
        System.out.print("Enter a person's name: ");
        String personName = scanner.nextLine(); // Read the person's name

        // Read the previous person's age
        System.out.print("Enter " + personName + "'s age: ");
        int personAge = scanner.nextInt(); // Read the person's age

        // Consume the leftover newline character
        scanner.nextLine();

        // Read a country name
        System.out.print("Enter a name of a country: ");
        String countryName = scanner.nextLine(); // Read the country name

        // Read a car's make and model
        System.out.print("Enter the make and model of a car:\n");
        System.out.print("Make: ");
        String carMake = scanner.nextLine(); // Read the make of the car
        System.out.print("Model: ");
        String carModel = scanner.nextLine(); // Read the car's model

        // Display the two short stories
        // Story 1
        System.out.println("\nStory 1:");
        System.out.print(personName + " lived in " + countryName + ".\n"
                + "At the age of " + personAge + ", " + personName
                + " purchased a(n) " + carModel + " made by " + carMake + ".\n\n");

        // Story 2
        System.out.println("Story 2:");
        System.out.print("After graduating from NIU, " + personName
                + " visited " + countryName + ".\n");
        System.out.print("The " + personAge + " year old graduate proceeded to explore "
                + countryName + " by renting a(n) " + carMake + " " + carModel + ".\n\n");

        // Story 2

        System.out.println("Story 2: [using the %s format, printf is needed!!!!!]");
        System.out.printf("After graduating from NIU, %s visited %s.\n", personName, countryName);
        System.out.printf("The %s year old graduate proceeded to explore %s by renting a(n) %s %s.\n", personAge,countryName,carMake,carModel);
    
        // Close the scanner
        scanner.close();
    }

}