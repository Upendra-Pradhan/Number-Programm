package Com.My_Package.java.Number;

public class PerfectSqure {
//	public static String check(int num) {
//	    
//		for(int i=1;i<=num/2;i++) {
//
//			if(num==i*i) {
//				return "Given no is Perfect Square";
//				
//			}
//		}
//		return "Given no is not Perfect Square";
//	}
//	public static void main(String[] args) {
//		int n=5;
//		System.out.println(check(n));
//		}
	
	
	//Another Process
	public static boolean check(int num) {
		int n=0;
		for(int i=1;i<=n;i++) {
			n=i*i;
			if(n==num) {
				return true;
			}
		}
		return false;
	}
	public static void main(String[] args) {
		if(check(4)) {
			System.out.println("It's a PerfectSqueare");
		}
		else {
			System.out.println("It's a not PerfectSquare");
		}
	}
	}



