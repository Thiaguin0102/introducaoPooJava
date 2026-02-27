package util;

public class CurrencyConverter {
	public static final double IOF = 0.06;
	
	public static double amount(double dolarPrice, double value) {
		double sum = dolarPrice * value;
		return sum + sum * IOF;
	}
}
