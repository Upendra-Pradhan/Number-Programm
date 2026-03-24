package Com.My_Package.java.Number;

public class FactorialRange {
	public static void check(int n1, int n2)
	{
		for (int i=n1;i<=n2;i++ ) {
			int fact=1;
			for (int j=1;j<=i ;j++ ) {
				fact=fact*j;
			}
				System.out.println(i+" Factorial is "+fact);

		}
	}
	public static void main(String[] args) {
		check(1,4);
	}

}
