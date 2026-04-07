package Com.My_Package.java.Number;

public class MultiplictionTable {
	public static void test(int n) {
		for (int i = 1; i <= 10; i++) {
			int m = n * 1;

			System.out.println(n + "*" + i + "=" + m * i);

		}
	}

	public static void main(String[] args) {
		test(5);
	}

}
