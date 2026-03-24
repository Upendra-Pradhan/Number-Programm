package Com.My_Package.java.Number;

public class PrimeNo2 {
	public static String Check(int n) {
		if (n<=1) {
			return "Not PrimeNo";
		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				return "Not PrimeNo";
			}
			
			
		}
		return " Prime No";
	}
	
	
	public static void main(String[] args) {
		System.out.println(Check(5));
	}

}
