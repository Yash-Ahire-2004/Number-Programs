package numberPrograms;

import java.util.Scanner;

public class PerfectNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number: ");
		int num = sc.nextInt();
		int sum = 0;
		int i = 1;
		while (i <= num / 2) {
			if (num % i == 0) {
				sum = sum + i;
			}
			System.out.println(sum);
			i++;
		}
		if (num == sum) {
			System.out.println(num + " is a Perfect Number");
		} else {
			System.out.println(num + " is not a Perfect Number");
		}
	}
}