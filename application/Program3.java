package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Products;

public class Program3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		
		Products x;
		x = new Products();
		
		System.out.println("Enter product information"); 
		System.out.print("Name: ");
		x.name = sc.nextLine();
		System.out.print("Price: ");
		x.price = sc.nextDouble();
		System.out.print("Quantity in Stock: ");
		x.quantity = sc.nextInt();
		
		
		System.out.println(x);
		
		System.out.printf("%nTVEnter the number of poducts to be added in stock: ");
		int y = sc.nextInt();
		x.addProducts(y);
		System.out.println("Update data: " + x);
		
		System.out.printf("%nEnter the number of poducts to be removed from stock:");
		int z = sc.nextInt();
		x.removeProducts(z);
		System.out.println("Update data: " + x);
		
		sc.close();
	}
}