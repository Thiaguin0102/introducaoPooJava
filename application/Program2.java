package application;

import java.util.Scanner;

import entities.Square;

public class Program2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Square x;
		x = new Square();
		
		System.out.println("Enter the sides of Square: ");
		x.lado1 = sc.nextDouble();
		x.lado2 = sc.nextDouble();
		
		double xArea = x.area2();
		
		System.out.printf("The sum of the sides of the Square is: %.2f", xArea);
		
		sc.close();
	}
}
