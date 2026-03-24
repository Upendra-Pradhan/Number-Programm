package Com.My_Package.java.Number;

import java.util.Scanner;

public class SpayNo {
	public static boolean isSpay(int num) {
		int product=1;
		int sum=0;
		int last=0;
		while(num !=0) {
			last=num%10;
			sum=sum+last;
			product=product*last;
			num=num/10;                     //123-->sum-->1+2+3=6
                                            // -->product-->1*2*3=6
		}
		return sum==product;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your Number");
		int a=sc.nextInt();
		//int num =1273;
		if(isSpay(a)) {
			System.out.println("Given no is Spay no");
			}
			else {
				System.out.println(" Given no is not Spay no");
		}
		
	}

}
