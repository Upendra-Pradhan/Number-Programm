package Com.My_Package.java.Number;

import java.util.Scanner;

public class DecitoBina {
	  public static int Dectobin( int dec) {
		  int bin=0, pow=1;
		  while(dec!=0) {
			  bin+=(dec%2)*pow;
			  dec/=2;
			  pow*=2; // /10
			  
		  }
		  return bin;
		  
	  }
	  public static void main(String[] args) {
		  Scanner sc=new Scanner(System.in);
		  System.out.println("Enter your number");
		  int dec=sc.nextInt();
		System.out.println(Dectobin(dec));
		sc.close();
	}

}
