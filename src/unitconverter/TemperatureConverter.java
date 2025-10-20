package unitconverter;

import java.util.Scanner;
import java.math.*;

public class TemperatureConverter {
	private float unitEntered, unitConverted, value, newValue = 0;
	public void temperatureConverter() {
		Scanner input = new Scanner(System.in);
		System.out.println("(1)Fahrenheit(°F)\n(2)Celsius(°C)\n(3)Kelvin(°K)\nType of unit being entered: ");//inputs unit to convert from
		unitEntered = input.nextFloat();//saves to unitEntered
		System.out.println("(1)Fahrenheit(°F)\n(2)Celsius(°C)\n(3)Kelvin(°K)\nType of unit to convert to: ");//inputs unit to convert to
		unitConverted = input.nextFloat();//saves to unitConverted
		System.out.println("Value: ");//inputs value to convert
		value = input.nextFloat();//saves to value
		if (unitEntered == 1 && unitConverted == 1){ //fahrenheit -> fahrenheit
			newValue = value;//calculates conversion
			System.out.println(value + "°F converted from fahrenheit -> fahrenheit = " + newValue + "°F\n");//displays results
		}
		if (unitEntered == 1 && unitConverted == 2) { //fahrenheit -> celsius
			newValue = Math.round((value - 32) * 5/9);//calculates conversion
			System.out.println(value + "°F converted from fahrenheit -> celsius = " + newValue + "°C\n");//displays results
		}
		if (unitEntered == 1 && unitConverted == 3) { //fahrenheit -> kelvin
			newValue = Math.round(((value - 32) * 5/9) + 273.15);//calculates conversion
			System.out.println(value + "°F converted from kelvin -> celsius = " + newValue + "°K\n");//displays results
		}
		if (unitEntered == 2 && unitConverted == 1) { //celsius -> fahrenheit
			newValue = Math.round(value * 1.8 + 32);//calculates conversion
			System.out.println(value + "°C converted from celsius -> fahrenheit = " + newValue + "°F\n");//displays results
		}
		if (unitEntered == 2 && unitConverted == 2) { //celsius -> celsius
			newValue = value;//calculates conversion
			System.out.println(value + "°C converted from celsius -> celsius = " + newValue + "°C\n");//displays results
		}
		if (unitEntered == 2 && unitConverted == 3) { //celsius -> kelvin
			newValue = Math.round(value + 273.15);//calculates conversion
			System.out.println(value + "°C converted from celsius -> kelvin = " + newValue + "°K\n");//displays results
		}
		if (unitEntered == 3 && unitConverted == 1) { //kelvin -> fahrenheit
			newValue = Math.round(((value - 273.15) * 9/5) + 32);//calculates conversion
			System.out.println(value + "°K converted from kelvin -> fahrenheit = " + newValue + "°F\n");//displays results
		}
		if (unitEntered == 3 && unitConverted == 2) { //kelvin -> celsius
			newValue = Math.round(value - 273.15);//calculates conversion
			System.out.println(value + "°K converted from kelvin -> celsius = " + newValue + "°C\n");//displays results
		}
		if (unitEntered == 3 && unitConverted == 3) { //kelvin -> kelvin
			newValue = value;//calculates conversion
			System.out.println(value + "°K converted from kelvin -> kelvin = " + newValue + "°K\n");//displays results
		}
	}
}
