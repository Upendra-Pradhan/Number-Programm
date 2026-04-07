package Com.My_Package.java.Number;

import java.util.Scanner;

public class Reverse {
	public static int reverse(int num) {
		int sum = 0;
		while (num > 0) {
			int last = num % 10;
			sum = (sum * 10) + last;
			num = num / 10;
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Number");
		int a = sc.nextInt();
		System.out.println(reverse(12345));
		sc.close();
	}

}
