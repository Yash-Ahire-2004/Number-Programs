package numberPrograms;

public class FindingFactorial {
	public static void main(String[] args) {
		factorial(4);
		factorial(0);
		for (int i = 1; i <= 5; i++) {
			System.out.println(i);
		}
	}

	public static void factorial(int num) {
		int fact = 1;
		for (int i = 1; i <= num; i++) {
			fact = fact * i;
		}
		System.out.println(fact);
	}
}