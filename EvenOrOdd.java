package numberPrograms;

public class EvenOrOdd {
	public static void main(String[] args) {
		printEvenOrodd(18);
		printEvenOrodd(125);
	}

	public static void printEvenOrodd(int num) {
		if (num % 2 == 0) {
			System.out.println(num + " is Even");
		} else
			System.out.println(num + " is Odd");
	}
}