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
		System.out.println("Hello! Welcome to Animal Rescue Center!");

	}// end of main

}// end of class

class Animal // blueprint, used to create animal objects
{
	private String[] name =
	{ "Ephraim", "Moises", "Abraham", "Lauren" };
	private String[] species =
	{ "Dog", "Cat", "Elephant", "Monkey" };
	private double[] weight =
	{ 100.00, 25.00, 420.00, 123.00 };
	private double[] dailyFoodAmount =
	{ 12.00, 4.00, 18.00, 5.00 };
}

	public Animal(String[] name, String[] species, double[] weight, double[] dailyFoodAmount) // the constructor
	{
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = dailyFoodAmount;
	}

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

}// end of class
