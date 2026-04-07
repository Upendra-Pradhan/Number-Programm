package Com.My_Package.java.Number;

import java.util.Scanner;

public class Palindrom {
	public static String palin(int num) {
		int temp = num;
		int res = 0;
		int last;

		while (num != 0) {
			last = num % 10;
			res = (res * 10) + last;
			num = num / 10;

		}
		if (res == temp) {
			return "The no is Pallindrom no";
		} else {
			return "The no is not Pllindrom no";

		}
	}

	public static void main(String[] args) {
		Scanner Sc = new Scanner(System.in);
		System.out.println("Enter your Number");
		int a = Sc.nextInt();
		System.out.println(palin(a));
		Sc.close();
	}
}




