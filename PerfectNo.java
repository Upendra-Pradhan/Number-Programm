
package Com.My_Package.java.Number;

public class PerfectNo {

	public static boolean check(int num) {

		if (num <= 0) {
			return false; 
		}

		int sum = 0;

		for (int i = 1; i <= num / 2; i++) {
			if (num % i == 0) {
				sum += i;
			}
		}

		return sum == num;
	}

	public static void main(String[] args) {

		int num = 800;

		if (check(num)) {
			System.out.println("Given number is Perfect Number");
		} else {
			System.out.println("Given number is Not Perfect Number");
		}
	}
}
