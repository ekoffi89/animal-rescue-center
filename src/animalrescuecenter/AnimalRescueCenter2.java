/**
 * 
 */
package animalrescuecenter;

/**
 * 
 */
public class AnimalRescueCenter2
{// start of class

	/**
	 * @param args
	 */
	public static void main(String[] args)
	{
		Animal animal1 = new Animal("Ephraim", "Dog", 100.0, 12.0);
		Animal animal2 = new Animal("Moises", "Cat", 25.0, 4.0);
		Animal animal3 = new Animal("Abraham", "Elephant", 420.0, 18.0);
		Animal animal4 = new Animal("Lauren", "Monkey", 123.0, 5.0);
	}// end of main

}// end of class

class Animal // blueprint, used to create animal objects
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
		return weight[0];
	}

	public double getDailyFoodAmount()
	{
		return dailyFoodAmount[0];
	}
// end of getters

	public static double[] calculateWeeklyFoodAmount(double[] weeklyFoodAmount, double[] dailyFoodAmount)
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
	}return weeklyFoodAmount;

	public static void determineWeightCategory(double[] weight, String[] weightCategory)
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

	public static void displayAnimalSummary(String[]animalName, double[]animalWeight, String[]weightCategory, double[]dailyFoodAmount, double[]weeklyFoodAmount)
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
{
	private String rescueName;
	private Animal[] animals;
	private int animalCount;
// all instance variables

	public RescueCenter(String rescueName)// the constructor
	{
		this.rescueName = rescueName;
		animalCount = 4;
	}

	// getters
	public String getRescueName();

	{
		return rescueName;

	}

	public int getAnimalCount();

	{
		return animalCount;
	}

	public void displayAnimalResults();

	{

	}

	// User Story 7: Calculate Total Weekly Food Required
	public static double calculateTotalWeeklyFood(double totalWeeklyFood, double[] weeklyFoodAmount)
	{
		totalWeeklyFood = 0;
		for (int weeklyFoodAmount = 0; weeklyFoodAmount[i] < weeklyFoodAmount; weeklyFoodAmount++)
		// make sure this is how you do it
		// L10 slide 31 says not to use doubles in for loops, and to use int instead.
		{
			totalWeeklyFood = totalWeeklyFood + weeklyFoodAmount[i];
		}
		System.out.println(totalWeeklyFood);
	}

	// User Story 8: Calculate Average Daily Food Amount
	public static double calculateAverageDailyFood(double[] dailyFoodAmount)

		{
		for (double[]dailyFoodAmount)
		int numOfAnimals = 5;
		double totalDailyFoodAmount = double[]dailyFoodAmount / numOfAnimals;
		// FIND OUT HOW TO WRITE THIS IN CODE (CORRECTLY)
		System.out.println(totalDailyFoodAmount);
	    if (totalDailyFoodAmount < 0);
	    System.out.println("Invalid");
		}

	// User Story 9: List Animals at or Above Average Daily Food Amount
	public static void displayAnimalsAtOrAboveAverage(String[] animalName, double[] totalFood, double averageFoodAmount)

		{
		for (averageFoodAmount)
		if (dailyFoodAmount >= averageFoodAmount)
		{
		System.out.println(animalName + dailyFoodAmount + "cups");
		}
		else
		{
		System.out.println("No animals above or at average");
		}
		}
}// end of class
