package Com.My_Package.java.Number;

public class Zyllum_or_Floum {
	public static boolean test(int n) {
		int product=1;
		int sum=0,last=0;
		while(n>0) {
			last=n%10;              
			sum=sum+last;                   //123-->sum-->1+2+3=6
                                            // -->product-->1*2*3=6
			product=product*last;
			n=n/10;
			
		}
		return sum==product;
		
	}
	public static void main(String[] args) {
		int n=1124;
		if(test(n)) {
			System.out.println(" It's Zyllum");
			
		}
		else {
			System.out.println("It's not zyllum");
		}
	}
	

}
//public class ZyllumNumber {
//    public static boolean isZyllum(int num) {
//        int sum = 0;
//        int product = 1;
//
//        while (num > 0) {
//            int digit = num % 10;
//            sum = sum + digit;
//            product = product * digit;
//            num = num / 10;
//        }
//
//        return sum == product;
//    }
//
//    public static void main(String[] args) {
//        int num = 1124;
//
//        if (isZyllum(num)) {
//            System.out.println(num + " is a Zyllum Number");
//        } else {
//            System.out.println(num + " is NOT a Zyllum Number");
//        }
//    }
//}
