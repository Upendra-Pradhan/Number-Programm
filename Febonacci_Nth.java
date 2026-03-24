package Com.My_Package.java.Number;

public class Febonacci_Nth {
	public static int check(int n) {
		int n1=0;
		int n2=1;
		int n3=0;
		for(int i=1;i<=n;i++) {
			n3=n1+n2;
			n1=n2;
			n2=n3;
			
		}
		return n3; 
	}
	public static void main(String[] args) {
		int n=7;
		System.out.println(check(n));
	}

}
