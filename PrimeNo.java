package Com.My_Package.java.Number;

public class PrimeNo {
	public static boolean Check(int num) {
		for (int i = 2; i <= num / 2; i++) {
			if (num % i == 0)
				return false;

		}
		return true;

	}

	public static void main(String[] args) {
		int num = 2;
		if (Check(num)) {
			System.out.println("It's a Prime Number");
		} else {
			System.out.println("It's not a Prime Number");
		}
	}

}
