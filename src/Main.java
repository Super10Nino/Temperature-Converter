import java.util.InputMismatchException;
import java.util.Scanner;

public class Main 
{
	public static void main(String[] args) 
	{

		double fahrenheit = 0.0;
		double celsius = 0.0;
		double kelvin = 0.0;
		String temperatureTypeFrom = "";
		String temperatureTypeTo = "";
		double result = 0.0;
		boolean check = false;
		boolean validInput = false;
		int intCheck = 0;
		Scanner input = new Scanner(System.in);

		System.out.println("What type would you like to convert from?");
		System.out.println("FAHRENHEIT \nCELSIUS \nKELVIN");
		temperatureTypeFrom = input.nextLine();
		while (!(temperatureTypeFrom.equalsIgnoreCase("FAHRENHEIT"))
				&& !(temperatureTypeFrom.equalsIgnoreCase("CELSIUS"))
				&& !(temperatureTypeFrom.equalsIgnoreCase("KELVIN"))) 
		{
			if (temperatureTypeFrom.equalsIgnoreCase("FAHRENHEIT") 
					|| temperatureTypeFrom.equalsIgnoreCase("CELSIUS")
					|| temperatureTypeFrom.equalsIgnoreCase("KELVIN"))
			{
				break;
			}
			else 
			{
				System.out.println("Invalid temperature type. Try again.");
				System.out.println("FAHRENHEIT \nCELSIUS \nKELVIN");
				temperatureTypeFrom = input.nextLine();
			}
		}

		System.out.println("What type would you like to convert to?");
		if (temperatureTypeFrom.equalsIgnoreCase("FAHRENHEIT")) 
		{
			System.out.println("CELSIUS \nKELVIN");
		} 
		else if (temperatureTypeFrom.equalsIgnoreCase("CELSIUS"))
		{
			System.out.println("FAHRENHEIT \nKELVIN");
		}
		else if (temperatureTypeFrom.equalsIgnoreCase("KELVIN"))
		{
			System.out.println("FAHRENHEIT \nCELSIUS");
		}
		temperatureTypeTo = input.nextLine();
		while (intCheck == 0) 
		{
			if (temperatureTypeFrom.equalsIgnoreCase(temperatureTypeTo)) 
			{
				System.out.println("Cannot convert the same temperature type. Try again.");
				if (temperatureTypeFrom.equalsIgnoreCase("FAHRENHEIT")) 
				{
					System.out.println("CELSIUS \nKELVIN");
					temperatureTypeTo = input.nextLine();
				} 
				else if (temperatureTypeFrom.equalsIgnoreCase("CELSIUS")) 
				{
					System.out.println("FAHRENHEIT \nKELVIN");
					temperatureTypeTo = input.nextLine();
				}
				else if (temperatureTypeFrom.equalsIgnoreCase("KELVIN")) 
				{
					System.out.println("FAHRENHEIT \nCELSIUS");
					temperatureTypeTo = input.nextLine();
				}
			}
			else if ((!(temperatureTypeFrom.equalsIgnoreCase(temperatureTypeTo)))
					&& (temperatureTypeTo.equalsIgnoreCase("FAHRENHEIT")
							|| temperatureTypeTo.equalsIgnoreCase("CELSIUS")
							|| temperatureTypeTo.equalsIgnoreCase("KELVIN"))) 
			{
				intCheck = 1;
				break;
			} 
			else 
			{
				System.out.println("Invalid input!");
				if (temperatureTypeFrom.equalsIgnoreCase("FAHRENHEIT")) 
				{
					System.out.println("CELSIUS \nKELVIN");
					temperatureTypeTo = input.nextLine();
				}
				else if (temperatureTypeFrom.equalsIgnoreCase("CELSIUS"))
				{
					System.out.println("FAHRENHEIT \nKELVIN");
					temperatureTypeTo = input.nextLine();
				} 
				else if (temperatureTypeFrom.equalsIgnoreCase("KELVIN")) 
				{
					System.out.println("FAHRENHEIT \nCELSIUS");
					temperatureTypeTo = input.nextLine();
				}
			}
		}

		while (!(temperatureTypeTo.equalsIgnoreCase("FAHRENHEIT")) 
				|| !(temperatureTypeTo.equalsIgnoreCase("CELSIUS"))
				|| !(temperatureTypeTo.equalsIgnoreCase("KELVIN"))) 
		{
			if (temperatureTypeTo.equalsIgnoreCase("FAHRENHEIT") 
					|| temperatureTypeTo.equalsIgnoreCase("CELSIUS")
					|| temperatureTypeTo.equalsIgnoreCase("KELVIN")) 
			{
				break;
			} 
			else 
			{
				System.out.println("Not a valid temperature type! Try again.");
				temperatureTypeTo = input.nextLine();
			}
		}

		if (temperatureTypeFrom.equalsIgnoreCase("FAHRENHEIT"))
		{
			while (check != true) 
			{
				System.out.println("What's the temperature in Fahrenheit?");
				while (validInput == false)
				{
					try
					{
						fahrenheit = input.nextDouble();
						validInput = true;
					} 
					catch (InputMismatchException e)
					{
						System.out.println("Invalid input. Try a number");
						input.next();
					}
				}

				if (temperatureTypeTo.equalsIgnoreCase("CELSIUS")) 
				{
					celsius = fahrenheitConversion(temperatureTypeTo, fahrenheit, result);
					System.out.printf("%.2f", celsius);
					System.out.print(" Celsius");
					check = true;
				}
				else if (temperatureTypeTo.equalsIgnoreCase("KELVIN")) 
				{
					kelvin = fahrenheitConversion(temperatureTypeTo, fahrenheit, result);
					System.out.printf("%.2f", kelvin);
					System.out.print(" Kelvin");
					check = true;
				}
				else
				{
					System.out.println("Not a valid temperature type!");
					check = false;
				}
			}
		}

		else if (temperatureTypeFrom.equalsIgnoreCase("CELSIUS")) 
		{
			while (check != true) 
			{
				System.out.println("What's the temperature in Celsius?");
				while (validInput == false)
				{
					try 
					{
						celsius = input.nextDouble();
						validInput = true;
					} 
					catch (InputMismatchException e)
					{
						System.out.println("Invalid input. Try a number");
						input.next();
					}
				}

				if (temperatureTypeTo.equalsIgnoreCase("FAHRENHEIT")) 
				{
					fahrenheit = celsiusConversion(temperatureTypeTo, celsius, result);
					System.out.printf("%.2f", fahrenheit);
					System.out.print(" Fahrenheit");
					check = true;
				}
				else if (temperatureTypeTo.equalsIgnoreCase("KELVIN")) 
				{
					kelvin = celsiusConversion(temperatureTypeTo, celsius, result);
					System.out.printf("%.2f", kelvin);
					System.out.print(" Kelvin");
					check = true;
				} 
				else 
				{
					System.out.println("Not a valid temperature type!");
					check = false;
				}
			}
		}

		else if (temperatureTypeFrom.equalsIgnoreCase("KELVIN")) 
		{
			while (check != true) 
			{
				System.out.println("What's the temperature in Kelvin?");
				while (validInput == false)
				{
					try
					{
						kelvin = input.nextDouble();
						validInput = true;
					} 
					catch (InputMismatchException e) {
						System.out.println("Invalid input. Try a number");
						input.next();
					}
				}

				if (temperatureTypeTo.equalsIgnoreCase("FAHRENHEIT")) 
				{
					fahrenheit = kelvinConversion(temperatureTypeTo, kelvin, result);
					System.out.printf("%.2f", fahrenheit);
					System.out.print(" Fahrenheit");
					check = true;
				} 
				else if (temperatureTypeTo.equalsIgnoreCase("CELSIUS"))
				{
					celsius = kelvinConversion(temperatureTypeTo, kelvin, result);
					System.out.printf("%.2f", celsius);
					System.out.print(" Celsius");
					check = true;
				} 
				else
				{
					System.out.println("Not a valid temperature type!");
					check = false;
				}
			}
		}
		else
		{
			System.out.println("Error"); // should be unreachable
		}
		input.close();
	}

	public static double fahrenheitConversion(String temperatureTypeTo, double temperature, double result) 
	{
		if (temperatureTypeTo.equalsIgnoreCase("CELSIUS")) 
		{
			result = (temperature - 32) / 1.8;
		}
		else if (temperatureTypeTo.equalsIgnoreCase("KELVIN"))
		{
			result = (temperature - 32) / 1.8 + 273.15;
		}
		return result;
	}

	public static double celsiusConversion(String temperatureTypeTo, double temperature, double result) 
	{
		if (temperatureTypeTo.equalsIgnoreCase("FAHRENHEIT"))
		{
			result = (temperature * 1.8) + 32;
		} 
		else if (temperatureTypeTo.equalsIgnoreCase("KELVIN")) 
		{
			result = temperature + 273.15;
		}
		return result;
	}

	public static double kelvinConversion(String temperatureTypeTo, double temperature, double result)
	{
		if (temperatureTypeTo.equalsIgnoreCase("FAHRENHEIT")) 
		{
			result = (temperature - 273.15) * 1.8 + 32;
		}
		else if (temperatureTypeTo.equalsIgnoreCase("CELSIUS")) 
		{
			result = temperature - 273.15;
		}
		return result;
	}
}