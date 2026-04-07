package Com.My_Package.java.Number;

public class FirstEven {
	public static String check(int num) {
		while (num > 10) {
			num = num / 10;
		}
		if (num % 2 == 0) {
			return "Given Number is even Number";
		} else {
			return "Given Number is Odd Number";
		}
	}

	public static void main(String[] args) {
		System.out.println(check(5));
	}

}
