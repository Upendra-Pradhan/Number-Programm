package Com.My_Package.java.Number;

public class Sunnyno {

	public static boolean test(int n) {
		int n2 = n + 1;
		for (int i = 1; i <= n; i++) {
			if (i * i == n2) {
				return true;
			}
		}
		return false;
	}

	public static void main(String[] args) {
		int n = 8;
		if (test(n)) {
			System.out.println("It's a Sunny no");
		} else {
			System.out.println("It's a not Sunny no");
		}
	}
}
