# Assignment 2 – Java Basics: Output, Input and Arithmetic
[![Java](https://img.shields.io/badge/Java-17%2B-orange.svg)](https://shields.io/)
[![Course](https://img.shields.io/badge/CSCI-470-red.svg)](https://shields.io/)

> Three small console programs for CSCI 470 (Java Programming, NIU, Spring 2026): a formatted information display with a random GPA, a fill-in-the-blank word game that builds two short stories from user input, and a recipe scaler that works out the ingredients for any number of waffles.

**Project structure**
---
```
PersonalInfo.java        # Part 1 – formatted output, Random
WordGame.java            # Part 2 – Scanner input, string concatenation vs printf
IngredientAdjuster.java  # Part 3 – ratios and %.2f formatting
```

**Installation**
---
1. `git clone https://github.com/Cadena310/CSCI470-Assignment2.git`
2. `cd CSCI470-Assignment2`
3. `javac *.java`
4. `java PersonalInfo`, `java WordGame` or `java IngredientAdjuster`

**Usage example**
---
`java IngredientAdjuster` (the base recipe makes 26 waffles):
```
3. Ingredient Adjuster

How many waffles do you want? 52
In order to make 52 waffles, you need:

	6.00 cups of sugar
	2.00 cup(s) of butter
	14.00 cups of flour
```

`java WordGame`:
```
2. Word Game

Enter a person's name: Alex
Enter Alex's age: 21
Enter a name of a country: Japan
Enter the make and model of a car:
Make: Toyota
Model: Supra

Story 1:
Alex lived in Japan.
At the age of 21, Alex purchased a(n) Supra made by Toyota.

Story 2:
After graduating from NIU, Alex visited Japan.
The 21 year old graduate proceeded to explore Japan by renting a(n) Toyota Supra.
```

`java PersonalInfo`:
```
1. Personal Information

High School Information:
	Name: Plano High School
	Address: 704 West Abe Street
 		 Plano, Illinois 60545
	Contact Number: (630) 552 - 7308
	GPA: 2.42
```

**Lessons learned**
---
Reading mixed input with `Scanner` (including clearing the leftover newline after `nextInt()`), building output with both string concatenation and `printf` format specifiers, generating values with `Random`, and scaling quantities with a simple ratio.
