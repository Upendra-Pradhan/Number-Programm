package Com.My_Package.java.Number;

public class SunnyNo2 {
	public static String check(int num) {
		int num1=num+1;
		for(int i=1; i<num/2; i++) {
			if(i*i == num) {
				return "Given Number is Sunny Number";
			}
		}
		return "Given Not Number is Sunny Number";
	}
	public static void main(String[] args) {
		System.out.println(check(8));
	}

}


