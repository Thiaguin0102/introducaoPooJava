package application;

import java.util.Locale;
import java.util.Scanner;

import util.CurrencyConverter;

public class Atividade {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		Locale.setDefault(Locale.US);
		
		System.out.print("What is the dollar price? ");
		double dollar = sc.nextDouble();
		System.out.print("How many dollars will be bougth? ");
		double qntDollars = sc.nextDouble();
		double c = CurrencyConverter.amount(dollar, qntDollars);
		System.out.printf("Amount to be paid in reais: %.2f", c);
		
		sc.close();
	}

}
