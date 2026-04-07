package Com.My_Package.java.Number;

public class PerfectSqure {
	public static String check(int num) {

		for (int i = 1; i <= num / 2; i++) {

			if (num == i * i) {
				return "Given Number is Perfect Square";

			}
		}
		return "Given Number is not Perfect Square";
	}

	public static void main(String[] args) {
		int n = 4;
		System.out.println(check(n));
	}
}
