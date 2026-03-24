package Com.My_Package.java.Number;

import java.util.Scanner;

public class Palindrom {
      public static String palin(int num) {
    	  int temp=num;
    	  int res=0;
    	  int last;
    	  while(num !=0) {
    		  last= num%10;
    		  res=(res*10)+last;
    		  num=num/10;
    		  
    	  }
    	  if(res==temp) {
    		  return "The no is Pallindrom no";
    	  }
    	  else {
    		  return "The no is not Pllindrom no";
    		  
    	  }
      }
      public static void main(String[] args) {
   	  Scanner Sc=new Scanner(System.in);
   	  System.out.println("Enter your Number");
    	  int a=Sc.nextInt();
    	  System.out.println(palin(a));
    	  Sc.close();
      }
}

//class Count{
//	 public static void main(String[] args) {
//		int n=101;
//		int temp=n;
//		int rev=0;
//		int last;
//		while(n>0) {
//			last=n%10;
//			rev=rev*10+last;
//			n=n/10;
//			
//		}
//		if(temp==rev) {
//			System.out.println("true");
//		}
//		else {
//			System.err.println("false");  
//		}
//	}
//	 
//}

//class Palindrome
//{
//	public static String test(int n)
//	{
//		int temp=n;
//		int last=0;
//		while(n>0)
//		{
//			int rem=n%10;
//			last=last*10+rem;
//			n=n/10;
//		}
//		if(temp==last)
//			return "Given Number is Palindrome number";
//		else
//			return "Given Number is not a Palindrome number";
//	}
//	public static void main(String[] args) 
//	{
//        int n=121;
//        String result=test(n);
//		System.out.println("Result:"+result);
//	}
//}
