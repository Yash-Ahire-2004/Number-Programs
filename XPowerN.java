package numberPrograms;

public class XPowerN {
	public static void main(String[] args) {
		System.out.println(xPowerN(2, 10));
		System.out.println(xPowerN(0, 0));
		System.out.println(xPowerN(5, 4));
	}

	public static int xPowerN(int x, int n) {
		int res = 1;
		for (int i = 1; i <= n; i++) {
			res = res * x;
		}
		return res;
	}
}