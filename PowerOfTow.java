package Com.My_Package.java.Number;

//  Perfect Number

public class PowerOfTow {
	public static  boolean check(int n) {
		if(n<1) {
			return false;
		}
		while(n%2==0) {
			n=n/2;
		}
		if(n==1) {
			return true;
			
		}
		else {
			return false;
		}
		
	
	}
	public static void main(String[] args) {
		System.out.println(check(4));
	}

}
