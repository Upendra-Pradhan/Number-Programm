package Com.My_Package.java.Number;

public class StartEven_Odd {
	public static void test(int n) {
		while (n > 10) {
			n = n / 10;
		}
		if (n % 2 == 0)
			System.out.println("It's Even number");
		else
			System.out.println("It's not Odd number");
	}

	public static void main(String[] args) {
		int n = 988;
		test(n);
	}

}
