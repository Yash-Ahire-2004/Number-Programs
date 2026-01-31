package numberPrograms;

import java.util.Scanner;

public class StrongNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number: ");
		int num = sc.nextInt();
		int temp = num;
		int sum = 0;

		while (num != 0) {
			int ld = num % 10;
			sum = sum + factorial(ld);
			num = num / 10;
		}

		if (temp == sum) {
			System.out.println(temp + " is a Strong Number");
		} else {
			System.out.println(temp + " is not a Strong Number");
		}
	}

	public static int factorial(int n) {
		int fact = 1;
		for (int i = 1; i <= n; i++) {
			fact = fact * i;
		}
		return fact;
	}
}