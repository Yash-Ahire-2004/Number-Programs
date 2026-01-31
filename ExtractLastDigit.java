package numberPrograms;

public class ExtractLastDigit {
	public static void main(String[] args) {
		printLastDigit(123);
		printLastDigit(0);
		printLastDigit(7896);
	}

	public static void printLastDigit(int num) {
		System.out.println(num % 10);
	}
}