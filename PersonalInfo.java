/********************************************************************
CSCI 470 - Assignment 2(PersonalInfo) - Spring 2026

Programmer: Alexander Cadena
Date Due: February 6, 2026

Purpose:    The purpose of this program is to display my personal information.
            The program will display the name, address, contact number, and
            GPA of my high school.
*********************************************************************/
import java.util.Random;    // Random class to generate GPA

public class PersonalInfo {
    public static void main(String[] args) {
        String highschoolName = "Plano High School";       //  Name of High school
        String highschoolAddress = "704 West Abe Street";  //  Address of High school
        String highschoolCity = "Plano";                   //  City of High school  
        String highschoolState = "Illinois";               //  State of High school
        String highschoolZipCode = "60545";                    //  Zip code of High school
        String highschoolPhone = "(630) 552 - 7308";       //  Phone number of High school
        double highschoolGPA;                              //  High school GPA
        
        Random gpa = new Random();  // Making a Random object   
        
        highschoolGPA = gpa.nextDouble(0.0, 4.0);  // Generate a GPA between 0.0 and 4.0
        
        //  Part 1: Personal Information
        System.out.println("1. Personal Information\n");

        // Display High school information
        System.out.println("High School Information:");  
        System.out.println("\tName: " + highschoolName);
        System.out.println("\tAddress: " + highschoolAddress + "\n " 
                            + "\t\t " + highschoolCity + ", " + highschoolState + " " + highschoolZipCode);
        System.out.println("\tContact Number: " + highschoolPhone);
        System.out.printf("\tGPA: %.2f\n", highschoolGPA);

    }
}