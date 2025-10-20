package unitconverter;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		int choice; //input for converter
		boolean on = true; //enables loop
		Scanner input = new Scanner(System.in);
		TemperatureConverter callTemperatureConverter = new TemperatureConverter();//imports TemperatureConverter
		CurrencyConverter callCurrencyConverter = new CurrencyConverter();//imports CurrencyConverter
		VolumeConverter callVolumeConverter = new VolumeConverter();//imports VolumeConverter
		while (on == true) {
			System.out.println("Unit Converter\n(1)Temperature converter\n(2)Currency converter\n(3)Volume converter\n");
			choice = input.nextInt();//saves to unitEntered
			if (choice == 1) {
				callTemperatureConverter.temperatureConverter();
			}
			if (choice == 2) {
				callCurrencyConverter.currencyConverter();
			}
			if (choice == 3) {
				callVolumeConverter.volumeConverter();
			}
		}
	}
}
