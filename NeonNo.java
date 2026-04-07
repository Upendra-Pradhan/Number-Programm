package Com.My_Package.java.Number;

public class NeonNo {
	public static boolean test(int num) {
		int sum = 0;
		int temp = num;
		int squre = num * num;

		while (squre != 0) {
			int last = squre % 10;
			sum = sum + last;// sum+=last;
			squre = squre / 10;

		}
		return sum == temp;
	}

	public static void main(String[] args) {
		if (test(9)) {
			System.out.println("Given no is Neon no");
		} else {
			System.err.println("Given no is not Neon no");
		}
	}

}
