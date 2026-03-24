package Com.My_Package.java.Number;

public class Factorial {
	public static  String Check(int num) {
		int fact=1;
		for(int i=1;i<=num;i++) {
			fact=fact*i;
		}
		return "Given no is Factorial no: " +fact;
		
		
		
	}
	public static void main(String[] args) {
		System.out.println(Check(3));
	}
	

}

//
//class Factorial
//{
//	public static int test(int n)
//	{
//		int fact=1;
//		for (int i=1;i<=n;i++) 
//		{
//			fact=fact*i;
//		}
//		return fact;
//	}
//	public static void main(String[] args) {
//		int n=5;
//		System.out.println(test(n));
//	}
//}