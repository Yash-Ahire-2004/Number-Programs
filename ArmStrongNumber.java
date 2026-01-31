package numberPrograms;

public class ArmStrongNumber {
	public static void main(String[] args) {
		int num = 153;
		int temp = num;
		int sum = 0;
		int count = countDigits(num);
		while (num != 0) {
			int ld = num % 10;
			sum = sum + xPowerN(ld, count);
			num = num / 10;
		}
		if (temp == sum) {
			System.out.println(temp + " is a ArmStrong Number");
		} else {
			System.out.println(temp + " is not a ArmStrong Number");
		}
	}

	public static int countDigits(int n) {
		int count = 0;
		while (n != 0) {
			count++;
			n = n / 10;
		}
		return count;
	}

	public static int xPowerN(int x, int n) {
		int res = 1;
		for (int i = 1; i <= n; i++) {
			res = res * x;
		}
		return res;
	}
}