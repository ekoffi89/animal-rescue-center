/**
 * 
 */
package animalrescuecenter;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/*
 * Name: [Your Name]
 * Class: CS1050
 * Description: Animal Rescue Center Analysis - Iteration 02
 */
public class AnimalRescueCenter2
// main class
{
	public static void main(String[] args)
	{
		displayProgramSummary();

		// ===== TEST 1 =====
		String fileName = "rescue1.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Happy Tails Rescue", 5);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\nEnding Analysis for: " + rescue.getRescueName());
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		displayProgramSummary();

		// ===== TEST 2 =====
		fileName = "rescue2.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Second Chance Rescue", 3);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		System.out.println("\nEnd of program");
	}

	// ================= SETUP =================
	public static void rescueSetUp(String fileName, RescueCenter rescue) throws FileNotFoundException
	{
		File inputFile = new File(fileName);
		Scanner fileScanner = new Scanner(inputFile);

		while (fileScanner.hasNext())
		{
			// Add code to read the values from the file
			// Implement using lecture and Dealership Example
			String name = fileScanner.next();
			String species = fileScanner.next();
			double weight = fileScanner.nextDouble();
			double dailyFoodAmount = fileScanner.nextDouble();

			Animal animal = new Animal(name, species, weight, dailyFoodAmount);
			rescue.addAnimal(animal);
		}

		fileScanner.close();
	}

	// ================= ANALYSIS =================
	public static void runAnalysis(RescueCenter rescue) throws FileNotFoundException
	{
		rescue.displayAnimalResults();

		System.out.println("\n========== " + rescue.getRescueName() + " Food Analysis ==========");
		System.out.println("Total number of animals: " + rescue.getAnimalCount());
		System.out.printf("Total weekly food required: %.2f cups%n", rescue.calculateTotalWeeklyFood());

		double average = rescue.calculateAverageDailyFood();
		System.out.printf("Average daily food amount: %.2f cups%n", average);
		rescue.displayAnimalsAtOrAboveAverageDailyFood(average);
		System.out.println("========================================");

		String outputFileName = rescue.getRescueName().replace(" ", "") + ".txt";
		rescue.writeAnimalsToFile(outputFileName);
	}

	// ================= DISPLAY =================
	public static void displayProgramSummary()
	{
		System.out.println("**************************************");
		System.out.println("Animal Rescue Center Analysis");
		System.out.println("**************************************");
		System.out.println("Reads animal information from a text file");
		System.out.println("Displays each animal's weight category and weekly food");
		System.out.println("Calculates average daily and total weekly food");
		System.out.println("Writes rescue information and analysis to a file");

		Animal animal1 = new Animal("Ephraim", "Dog", 100.0, 12.0);
		Animal animal2 = new Animal("Moises", "Cat", 25.0, 4.0);
		Animal animal3 = new Animal("Abraham", "Elephant", 420.0, 18.0);
		Animal animal4 = new Animal("Lauren", "Monkey", 123.0, 5.0);
		
		Animal animal[] = new Animal[4]
	}
}

//================= ANIMAL CLASS =================
//After independently implementing and testing the Animal class,
//add your completed Animal class below.

//================= RESCUE CENTER CLASS =================
//After independently implementing and testing each RescueCenter
//method, add your completed RescueCenter class below.

class Animal // blueprint, used to create animal objects
// represents an individual animal and their attributes.
// private instance variables to protect the data
// constructor to initialize the info of each animal
{
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;
	// all the instance variables

	public Animal(String name, String species, double weight, double dailyFoodAmount) // the constructor
	{
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = dailyFoodAmount;
	}

// start of getters
	public String getName()
	{
		return name[0];
	}

	public String getSpecies()
	{
		return species[0];
	}

	public double getWeight()
	{
		return weight[i];
	}

	public double getDailyFoodAmount()
	{
		return dailyFoodAmount[i];
	}
// end of getters

	public static void determineWeightCategory(double[] weight, String[] weightCategory)
	// determine the weight category for each animal
	{
		// M04 L15
		for (int i = 0; i < weight.length; i++)
			if (weight[i] <= 20)
			{
				System.out.println("Small");
			} else if (weight[i] <= 50)
			{
				System.out.println("Medium");
			} else if (weight[i] <= 100)
			{
				System.out.println("Large");
			} else if (weight[i] > 100)
			{
				System.out.println("Extra Large");
			} else
			{
				System.out.println("Invalid");
			}
	}

	public static double[] calculateWeeklyFoodAmount(double[] weeklyFoodAmount, double[] dailyFoodAmount)
	// Calculate each animal's weekly food amount
	{
		for (int i = 0; i < dailyFoodAmount.length; i++)
		{
			if (dailyFoodAmount[i] > 0)
			{
				weeklyFoodAmount[i] = dailyFoodAmount[i] * 7;
				System.out.println(weeklyFoodAmount[i] + "cups");
			} else
			{
				System.out.println("invalid");

			}
		}
		return dailyFoodAmount;
	}

	public static void displayAnimalSummary(String[]animalName, double[]animalWeight, String[]weightCategory, double[]dailyFoodAmount, double[]weeklyFoodAmount)
    // Displays the information for every animal
	{
    if (animalName has no spaces)
    // find out how to write this in code
    System.out.println(animalName);
    else { System.out.println("invalid. Name must be one word. No spaces.");
    }
    if (animalWeight > 0)
    {
    System.out.println(animalWeight);
    }
    else (animalWeight < 0);
    {
    System.out.println("Invalid. Weight must be more than 0.");
    }
    if (dailyFoodAmount > 0)
    {
    System.out.println(dailyFoodAmount + "cups");
    }
    else (dailyFoodAmount < 0);
    {
    System.out.println("Invalid. Food amount must be greater than 0.");
    }
    if (weightCategory = small,medium,large,extra large)
    // find out how to write this in code
    {
    System.out.println(weightCategory);
    }
    else System.out.println("invalid.");
    if (weeklyFoodAmount > 0)
    {
    System.out.println(weeklyfoodAmount);
    }
    else (weeklyFoodAmount < 0);
    {
    System.out.println("invalid");
    }
    }

}// end of class

public class RescueCenter
// class that will allow animals to be added while respecting the amount of animals that can be at the center.
// Displays animal info, calculated total weekly food and average daily food, and highlights the animals eating at or above the average
// writes animal info to an output file
{
	private String rescueName;
	private Animal[] animals = new Animal[4];
	private int animalCount;
// all instance variables

	public RescueCenter(String rescueName)// the constructor
	{
		this.rescueName = rescueName;
		animalCount = 4;
	}

	// getters
	public String getRescueName()

	{
		return rescueName;

	}

	public int getAnimalCount()

	{
		return animalCount;
	}

	public void addAnimal(Animal animal);

	{
		for (int i = 0; i < animalCount; i++)
		{
			System.out.println("name:" + Animal.getName());
			System.out.println("species:" + Animal.getSpecies());
			System.out.println("weight:" + Animal.getWeight());
			System.out.println("daily food:" + Animal.getDailyFoodAmount());
		}
	}

	public void displayAnimalResults();

	{

	}

	// calculates all the weekly food required
	public static double calculateTotalWeeklyFood()
	{
		totalWeeklyFood = 0;
		for (int i = 0; i < weeklyFoodAmount; i++)
		// make sure this is how you do it
		// L10 slide 31 says not to use doubles in for loops, and to use int instead.
		{
			totalWeeklyFood = totalWeeklyFood + weeklyFoodAmount[i];
		}
		System.out.println(totalWeeklyFood);
		return totalWeeklyFood;
	}

	// Calculate Average Daily Food Amount
	public static double calculateAverageDailyFood(double[] dailyFoodAmount)

	{
		for (int i = 0; i < dailyFoodAmount; i++)
		{

			int numOfAnimals = 5;
			double totalDailyFoodAmount = dailyFoodAmount / numOfAnimals;
		}
		System.out.println(totalDailyFoodAmount);
		if (totalDailyFoodAmount < 0)
			;
		System.out.println("Invalid");
	}

	// User Story 9: List Animals at or Above Average Daily Food Amount
	public static void displayAnimalsAtOrAboveAverage(String[] animalName, double[] totalFood, double averageFoodAmount)

	{
		if (dailyFoodAmount >= averageFoodAmount)
		{
			System.out.println(animalName + dailyFoodAmount + "cups");
		} else
		{
			System.out.println("No animals above or at average");
		}
	}

	public void writeAnimalsToFile(String outputFile) throws FileNotFoundException
	// writes all animal details to a file
	{
		PrintWriter writer = new PrintWriter(outputFile);
		writer.println("Welcome to" + rescueName);
		writer.println("Animal Count:" + animalCount);
		writer.println("Weekly Food Required:" + weeklyFoodAmount + "cups");
		writer.println("Average daily food amount" + dailyFoodAmount);
		writer.println("Animals at or aboce the average daily food amount");
		String absoluteFilePath = gradeFile.getAbsolutePath();
		writer.close();
		// M05 L23
	}

}// end of class
