package unitconverter;

import java.util.Scanner;
import java.math.*;

public class VolumeConverter {
	private float unitEntered, unitConverted, value, newValue = 0;
	public void volumeConverter() {
		Scanner input = new Scanner(System.in);
		System.out.println("(1)Cubic metres (m3)\\n(2)Cubic centimetres (cm3)\\n(3)Cubic millimetres (mm3)\\nType of unit being entered: ");//inputs unit to convert from
		unitEntered = input.nextFloat();//saves to unitEntered
		System.out.println("(1)Cubic metres (m3)\\n(2)Cubic centimetres (cm3)\\n(3)Cubic millimetres (mm3)\\nType of unit to convert to: ");//inputs unit to convert to
		unitConverted = input.nextFloat();//saves to unitConverted
		System.out.println("Value: ");//inputs value to convert
		value = input.nextFloat();//saves to value
		if (unitEntered == 1 && unitConverted == 1){ //cubic metres -> cubic metres
			newValue = value;//calculates conversion
			System.out.println(value + "m3 converted from cubic metres -> cubic metres = " + newValue + "m3\n");//displays results
		}
		if (unitEntered == 1 && unitConverted == 2) { //cubic metres -> cubic centimetres
			newValue = Math.round(value * 1000000);//calculates conversion
			System.out.println(value + "m3 converted from cubic metres -> cubic centimetres = " + newValue + "cm3\n");//displays results
		}
		if (unitEntered == 1 && unitConverted == 3) { //cubic metres -> cubic millimetres
			newValue = Math.round(value * 1000000000);//calculates conversion
			System.out.println(value + "m3 converted from cubic metres -> cubic millimetres = " + newValue + "mm3\n");//displays results
		}
		if (unitEntered == 2 && unitConverted == 1) { //cubic centimetres -> cubic metres
			newValue = Math.round(value / 1000000);//calculates conversion
			System.out.println(value + "cm3 converted from cubic centimetres -> cubic metres = " + newValue + "m3\n");//displays results
		}
		if (unitEntered == 2 && unitConverted == 2) { //cubic centimetres -> cubic centimetres
			newValue = value;//calculates conversion
			System.out.println(value + "cm3 converted from cubic centimetres -> cubic centimetres = " + newValue + "cm3\n");//displays results
		}
		if (unitEntered == 2 && unitConverted == 3) { //cubic centimetres -> cubic millimetres
			newValue = Math.round(value * 1000);//calculates conversion
			System.out.println(value + "cm3 converted from cubic centimetres -> kelvin = " + newValue + "mm3\n");//displays results
		}
		if (unitEntered == 3 && unitConverted == 1) { //cubic millimetres -> cubic metres
			newValue = Math.round(value / 1000000000);//calculates conversion
			System.out.println(value + "mm3 converted from cubic millimetres -> cubic metres = " + newValue + "m3\n");//displays results
		}
		if (unitEntered == 3 && unitConverted == 2) { //cubic millimetres -> cubic centimetres
			newValue = Math.round(value / 1000);//calculates conversion
			System.out.println(value + "mm3 converted from cubic millimetres -> cubic centimetres = " + newValue + "cm3\n");//displays results
		}
		if (unitEntered == 3 && unitConverted == 3) { //cubic millimetres -> cubic millimetres
			newValue = value;//calculates conversion
			System.out.println(value + "mm3 converted from cubic millimetres -> cubic millimetres = " + newValue + "mm3\n");//displays results
		}
	}
}
