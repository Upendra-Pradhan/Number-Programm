package Com.My_Package.java.Number;

public class Amstrong {
	public static int Check(int n) {
		int temp=n;
		int sum=0;
		while(n>0) {
			int last=n%10;
			sum+=last*last*last;
			n=n/10;
			
		}
		if(sum==temp) {
			System.out.println("Given no is Armstrong");
		}
		else {
			System.out.println("Given no is not Armstrong");
		}
		return sum;
	}
	
	
	public static boolean Print(int n) {
		int s=0, t=n;
		while(n>0) {
			int l=n%10;
			s=(s*10)+l;
			n/=10;
		}
		if(t==s) {return true;}
		else { return false;}
	}
	public static void main(String[] args) {
		int n=153;
		System.out.println(Check(n));
		System.out.println(Print(121));
	}

}

