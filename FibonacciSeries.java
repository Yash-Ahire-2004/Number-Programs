package numberPrograms;

import java.util.Scanner;

public class FibonacciSeries {
	public static void main(String[] args) {
		int a = 0;
		int b = 1;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of n: ");
		int n = sc.nextInt();

		if (n == 1) {
			System.out.println(0);
		} else if (n == 2) {
			System.out.println(a);
			System.out.println(b);
		} else if (n >= 3) {
			System.out.println(a);
			System.out.println(b);
			for (int i = 3; i <= n; i++) {
				int c = a + b;
				a = b;
				b = c;
				System.out.println(c);
			}
		}
	}
}