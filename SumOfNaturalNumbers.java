package numberPrograms;

import java.util.Scanner;

public class SumOfNaturalNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int i = 1;
		int sum = 0;
		System.out.println("Enter the value of N: ");
		int n = sc.nextInt();
		while (i < n) {
			sum = sum + i;
			i++;
		}
		System.out.println("sum of 1st " + n + " Natural Number is: " + sum);
	}
}