package Com.My_Package.java.Number;

public class Sunnyno {
//	public static String test(int num) {
//		int num1=num+1;
//		for(int i=1;i<=num/2;i++) {
//			if(i*i==num) {
//				return "Given no is Sunny no";
//				
//			}
//			
//		}
//		return "Given no is not Sunny no";
//	}
//	public static void main(String[] args) {
//		int num=8;
//		System.out.println(test(num));
//	}
    //Another Process
	public static boolean test(int n) {
		int n2=n+1;
		for(int i=1;i<=n;i++) {
			if(i*i==n2) {
				return true;
			}
		}
		return false;
	}
	public static void main(String[] args) {
		int n=8;
		if(test(n)) {
			System.out.println("It's a Sunny no");
		}
		else {
			System.out.println("It's a not Sunny no");
		}
	}
}
