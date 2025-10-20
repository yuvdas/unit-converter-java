package unitconverter;

import java.util.Scanner;
import java.math.*;

public class CurrencyConverter {
	private float unitEntered, unitConverted, value, newValue = 0;
	public void currencyConverter() {
		Scanner input = new Scanner(System.in);
		System.out.println("(1)Dollars($)\\n(2)Pounds(£)\\n(3)Euros(€)\\nType of unit being entered: ");//inputs unit to convert from
		unitEntered = input.nextFloat();//saves to unitEntered
		System.out.println("(1)Dollars($)\\n(2)Pounds(£)\\n(3)Euros(€)\\nType of unit to convert to: ");//inputs unit to convert to
		unitConverted = input.nextFloat();//saves to unitConverted
		System.out.println("Value: ");//inputs value to convert
		value = input.nextFloat();//saves to value
		if (unitEntered == 1 && unitConverted == 1){ //dollars -> dollars
			newValue = value;//calculates conversion
			System.out.println(value + " converted from dollars -> dollars = $" + newValue + "\n");//displays results
		}
		if (unitEntered == 1 && unitConverted == 2) { //dollars -> pounds
			newValue = Math.round(value * 0.81);//calculates conversion
			System.out.println(value + " converted from dollars -> pounds = £" + newValue + "\n");//displays results
		}
		if (unitEntered == 1 && unitConverted == 3) { //dollars -> euros
			newValue = Math.round(value * 0.93);//calculates conversion
			System.out.println(value + " converted from dollars -> euros = €" + newValue + "\n");//displays results
		}
		if (unitEntered == 2 && unitConverted == 1) { //pounds -> dollars
			newValue = Math.round(value * 1.24);//calculates conversion
			System.out.println(value + " converted from pounds -> dollars = $" + newValue + "\n");//displays results
		}
		if (unitEntered == 2 && unitConverted == 2) { //pounds -> pounds
			newValue = value;//calculates conversion
			System.out.println(value + " converted from pounds -> pounds = £" + newValue + "\n");//displays results
		}
		if (unitEntered == 2 && unitConverted == 3) { //pounds -> euros
			newValue = Math.round(value * 1.15);//calculates conversion
			System.out.println(value + " converted from pounds -> euros = €" + newValue + "\n");//displays results
		}
		if (unitEntered == 3 && unitConverted == 1) { //euros -> dollars
			newValue = Math.round(((value * 1.87) * 9/5) + 32);//calculates conversion
			System.out.println(value + " converted from euros -> dollars = $" + newValue + "\n");//displays results
		}
		if (unitEntered == 3 && unitConverted == 2) { //euros -> pounds
			newValue = Math.round(value * 0.87);//calculates conversion
			System.out.println(value + " converted from euros -> pounds = £" + newValue + "\n");//displays results
		}
		if (unitEntered == 3 && unitConverted == 3) { //euros -> euros
			newValue = value;//calculates conversion
			System.out.println(value + " converted from euros -> euros = €" + newValue + "\n");//displays results
		}
	}
}