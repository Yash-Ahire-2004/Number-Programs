package numberPrograms;

public class ReverseNumber {
	public static void main(String[] args) {
		int num = 1234;
		int temp = num;
		int rev = 0;

		while (num != 0) {
			int ld = num % 10;
			rev = rev * 10 + ld;
			num = num / 10;
		}
		System.out.println("Reverse of " + temp + " is " + rev);
	}
}