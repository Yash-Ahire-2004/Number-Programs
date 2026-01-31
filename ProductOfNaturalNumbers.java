package numberPrograms;

import java.util.Scanner;

public class ProductOfNaturalNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int i = 1;
		int prod = 1;
		System.out.println("Enter the value of N: ");
		int n = sc.nextInt();
		while (i < n) {
			prod = prod * i;
			i++;
		}
		System.out.println("Product of 1st " + n + " Natural Number is: " + prod);
	}
}