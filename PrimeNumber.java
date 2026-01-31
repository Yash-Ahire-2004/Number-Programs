package numberPrograms;

public class PrimeNumber {
	public static void main(String[] args) {
		System.out.println(isPrime(7) ? "7 is Prime Number" : "7 is not Prime Number");
		System.out.println(isPrime(33));

		for (int i = 1; i <= 100; i++) {
			if (isPrime(i)) {
				System.out.println("Prime Number is: " + i);
			}
		}
	}

	public static boolean isPrime(int num) {
		int count = 0;
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				count++;
			}
		}
		return count == 2;
	}
}