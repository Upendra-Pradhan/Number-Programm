package Com.My_Package.java.Number;

import java.util.Scanner;

public class LCM {
	public static String test(int a, int b) {
		int lcm = a > b ? a : b;
		while (true) {
			if (lcm % a == 0 && lcm % b == 0) {
				return ("lcm is:" + lcm);
			}
			lcm++;

		}

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st number");
		int a = sc.nextInt();
		System.out.println("Enter 2nd Number");
		int b = sc.nextInt();
		System.out.println(test(3, 44));

	}

}
