package numberPrograms;

public class CountDigitsInNumber {
	public static void main(String[] args) {
		int num = 568;
		int temp = num;
		int count = 0;
		do {
			count++;
			num = num / 10;
		} while (num != 0);
		System.out.println("The Number of Digit present in " + temp + " is " + count);
	}
}