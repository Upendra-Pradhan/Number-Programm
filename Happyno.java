package Com.My_Package.java.Number;

public class Happyno {
	public static String Check_Happyno(int num) {
		while (true) {
			int sum = 0;

			while (num != 0) {
				int last = num % 10;
				sum = sum + last * last;
				num = num / 10;

			}
			num = sum;
			if (sum == 1) {
				return "Given no is Happy no";

			} else if (sum == 4) {
				return "Given no is not Happy no";
			}
		}
	}

	public static void main(String[] args) {
		int num = 10;
		System.out.println(Check_Happyno(num));
	}

}
