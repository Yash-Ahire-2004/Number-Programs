package numberPrograms;

import java.util.Scanner;

public class NumbersFrom1ToN {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int i = 1;
		System.out.println("Enter the value of N: ");
		int n = sc.nextInt();
		while (i <= n) {
			System.out.println(i);
			i++;
		}
	}
}